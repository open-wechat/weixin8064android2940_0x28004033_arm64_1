package qp4;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.format.DateUtils;
import android.text.format.Time;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes7.dex */
public abstract class s {
    public static CharSequence a(CharSequence charSequence, Time time) {
        int i16;
        int i17;
        String aMPMString;
        String monthString;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        int length = charSequence.length();
        boolean z16 = false;
        int i18 = 0;
        while (i18 < length) {
            char cCharAt = spannableStringBuilder.charAt(i18);
            int length2 = 1;
            boolean z17 = true;
            if (cCharAt == '\'') {
                int i19 = i18 + 1;
                if (i19 >= length || spannableStringBuilder.charAt(i19) != '\'') {
                    spannableStringBuilder.delete(i18, i19);
                    int i26 = length - 1;
                    length2 = z16 ? 1 : 0;
                    int i27 = i18;
                    while (i27 < i26) {
                        if (spannableStringBuilder.charAt(i27) == '\'') {
                            int i28 = i27 + 1;
                            if (i28 >= i26 || spannableStringBuilder.charAt(i28) != '\'') {
                                spannableStringBuilder.delete(i27, i28);
                                break;
                            }
                            spannableStringBuilder.delete(i27, i28);
                            i26--;
                            length2++;
                            i27 = i28;
                        } else {
                            i27++;
                            length2++;
                        }
                    }
                } else {
                    spannableStringBuilder.delete(i18, i19);
                }
                length = spannableStringBuilder.length();
            } else {
                int i29 = 1;
                while (true) {
                    i16 = i18 + i29;
                    if (i16 >= length || spannableStringBuilder.charAt(i16) != cCharAt) {
                        break;
                    }
                    i29++;
                }
                if (cCharAt != 'A') {
                    if (cCharAt == 'E') {
                        i17 = i18;
                        aMPMString = DateUtils.getDayOfWeekString(time.weekDay + 1, i29 >= 4 ? 10 : 20);
                    } else if (cCharAt == 'a') {
                        i17 = i18;
                        aMPMString = DateUtils.getAMPMString(time.hour < 12 ? z16 ? 1 : 0 : 1);
                    } else if (cCharAt == 'd') {
                        i17 = i18;
                        aMPMString = b(time.monthDay, i29);
                    } else if (cCharAt == 'h') {
                        i17 = i18;
                        int i36 = time.hour;
                        if (i36 == 0) {
                            i36 = 12;
                        }
                        if (i36 > 12) {
                            i36 -= 12;
                        }
                        aMPMString = "" + i36;
                    } else if (cCharAt == 'k') {
                        i17 = i18;
                        aMPMString = b(time.hour, i29);
                    } else if (cCharAt == 'm') {
                        i17 = i18;
                        aMPMString = b(time.minute, i29);
                    } else if (cCharAt != 's') {
                        if (cCharAt == 'L' || cCharAt == 'M') {
                            i17 = i18;
                            int i37 = time.month;
                            monthString = i29 >= 4 ? DateUtils.getMonthString(i37, 10) : i29 == 3 ? DateUtils.getMonthString(i37, 20) : b(i37 + 1, i29);
                        } else if (cCharAt == 'y') {
                            i17 = i18;
                            int i38 = time.year;
                            monthString = i29 <= 2 ? b(i38 % 100, 2) : String.format(Locale.getDefault(), "%d", Integer.valueOf(i38));
                        } else if (cCharAt != 'z') {
                            aMPMString = null;
                            i17 = i18;
                        } else {
                            TimeZone timeZone = TimeZone.getDefault();
                            timeZone.inDaylightTime(new Date(time.toMillis(z16)));
                            if (i29 < 2) {
                                long rawOffset = (timeZone.getRawOffset() + time.gmtoff) / 1000;
                                StringBuilder sb6 = new StringBuilder();
                                if (rawOffset < 0) {
                                    sb6.insert(z16 ? 1 : 0, "-");
                                    rawOffset = -rawOffset;
                                } else {
                                    sb6.insert(z16 ? 1 : 0, "+");
                                }
                                i17 = i18;
                                sb6.append(b((int) (rawOffset / 3600), 2));
                                sb6.append(b((int) ((rawOffset % 3600) / 60), 2));
                                aMPMString = sb6.toString();
                                z16 = false;
                            } else {
                                i17 = i18;
                                if (time.isDst != 0) {
                                    z16 = false;
                                } else {
                                    z16 = false;
                                    z17 = false;
                                }
                                monthString = timeZone.getDisplayName(z17, z16 ? 1 : 0);
                            }
                        }
                        aMPMString = monthString;
                    } else {
                        i17 = i18;
                        aMPMString = b(time.second, i29);
                    }
                } else {
                    i17 = i18;
                    aMPMString = DateUtils.getAMPMString(time.hour < 12 ? z16 ? 1 : 0 : 1);
                }
                i18 = i17;
                if (aMPMString != null) {
                    spannableStringBuilder.replace(i18, i16, (CharSequence) aMPMString);
                    length2 = aMPMString.length();
                    length = spannableStringBuilder.length();
                } else {
                    length2 = i29;
                }
            }
            i18 += length2;
        }
        return charSequence instanceof Spanned ? new SpannedString(spannableStringBuilder) : spannableStringBuilder.toString();
    }

    public static String b(int i16, int i17) {
        if (i17 != 2) {
            return String.format(Locale.getDefault(), "%0" + i17 + "d", Integer.valueOf(i16));
        }
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }
}
