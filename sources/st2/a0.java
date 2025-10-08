package st2;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import aw0.b3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AlbumSelectImageChangeEvent;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ft2.i2;
import ft2.p0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class a0 {

    /* renamed from: a */
    public static final String[] f358895a = {"DCIM/Video screenshots", "DCIM/Screen recordings", "DCIM/ScreenRecorder", "Movies/Screenrecords"};

    /* renamed from: b */
    public static final int f358896b = vj0.b.m().substring(0, vj0.b.m().length() - 1).toLowerCase().hashCode();

    /* renamed from: c */
    public static final int f358897c = b("DCIM/Camera");

    /* renamed from: d */
    public static final int f358898d = b("download");

    /* renamed from: e */
    public static final ArrayList f358899e = new ArrayList(3);

    /* renamed from: f */
    public static final ArrayList f358900f = new ArrayList(4);

    static {
        String[] strArr = {"Pictures/Screenshots", "DCIM/Screenshots", "Screenshot"};
        for (int i16 = 0; i16 < 3; i16++) {
            f358899e.add(Integer.valueOf(b(strArr[i16])));
        }
        String[] strArr2 = f358895a;
        for (int i17 = 0; i17 < 4; i17++) {
            f358900f.add(Integer.valueOf(b(strArr2[i17])));
        }
    }

    public static int a(String str) {
        PInt pInt = new PInt();
        b3.j(str, pInt, new PInt());
        return pInt.value;
    }

    public static int b(String str) {
        return (Environment.getExternalStorageDirectory().toString() + "/" + str).toLowerCase().hashCode();
    }

    public static String c(String str, i2 i2Var, long j16) {
        if (str != null) {
            return str.concat("#*$").concat(i2Var != null ? i2Var.f233439f : "").concat(String.valueOf(j16));
        }
        throw new NullPointerException("getCacheKey filePath is null!!!");
    }

    public static String d(String str, i2 i2Var, int i16) {
        if (str != null) {
            return str.concat("#*$").concat(i2Var != null ? i2Var.f233439f : "").concat(-1 != i16 ? String.valueOf(i16) : "");
        }
        throw new NullPointerException("getDecodeTaskKey filePath is null!!!");
    }

    public static String e(long j16) {
        return j16 >= 1073741824 ? String.format("%dG", Long.valueOf(((j16 / 1024) / 1024) / 1024)) : j16 >= 1048576 ? String.format("%dM", Long.valueOf((j16 / 1024) / 1024)) : j16 > 0 ? String.format("%dK", Long.valueOf(j16 / 1024)) : "";
    }

    public static String f(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        int i16 = length - 1;
        if (str.charAt(i16) == '/') {
            int iLastIndexOf = str.lastIndexOf(47, length - 2);
            return str.substring(iLastIndexOf <= 0 ? 0 : iLastIndexOf + 1, i16);
        }
        int iLastIndexOf2 = str.lastIndexOf(47);
        return iLastIndexOf2 <= 0 ? str : str.substring(iLastIndexOf2 + 1);
    }

    public static String g(String str) {
        if (str == null) {
            throw new NullPointerException("getFilePathFromKey key is null!!!");
        }
        int iIndexOf = str.indexOf("#*$");
        if (iIndexOf > 0) {
            return str.substring(0, iIndexOf);
        }
        throw new NullPointerException("getFilePathFromKey end <= 0!!!");
    }

    public static long h() {
        try {
            return ho.c.k();
        } catch (Exception e16) {
            m2.j("MicroMsg.GalleryUtil", "[getMaxSendVideoSize] catch exception:" + e16.getMessage(), null);
            return 0L;
        }
    }

    public static String i(Context context, int i16, int i17, int i18, String str, boolean z16, ArrayList arrayList, boolean z17, boolean z18) {
        String str2;
        String str3;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_enable_vlog, false);
        boolean zNa2 = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_story_enable_vlog, false);
        int iR = j1.b().m() ? j1.u().d().r(y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) : 0;
        boolean z19 = iR == 1 || zNa;
        boolean z26 = iR == 1 || zNa2;
        String strValueOf = String.valueOf(i18);
        if (z17) {
            str3 = "";
            str2 = "";
        } else {
            str2 = strValueOf;
            str3 = "/";
        }
        if ((context instanceof Activity) && ((Activity) context).getIntent().getBooleanExtra("key_force_preview_on_confirm", false)) {
            if (i17 == 0 || i18 <= 1) {
                return context.getString(R.string.ww);
            }
            return context.getString(R.string.ww) + "(" + i17 + str3 + str2 + ")";
        }
        if (i16 == 4) {
            if (z19 && j(arrayList, true)) {
                return context.getString(R.string.fj3) + "(" + i17 + str3 + str2 + ")";
            }
            if (i17 == 0 || i18 <= 1) {
                return context.getString(R.string.fj2);
            }
            return context.getString(R.string.fj2) + "(" + i17 + str3 + str2 + ")";
        }
        if (i16 != 11) {
            if (i16 != 19) {
                if (i16 != 22) {
                    if (i16 != 25) {
                        if (i16 != 7) {
                            if (i16 != 8 && i16 != 28) {
                                if (i16 != 29) {
                                    if (i16 != 33) {
                                        if (i16 != 34 && i16 != 45) {
                                            if (i16 != 46) {
                                                switch (i16) {
                                                    case 13:
                                                        break;
                                                    case 14:
                                                        break;
                                                    default:
                                                        switch (i16) {
                                                            case 36:
                                                            case 38:
                                                            case 40:
                                                                break;
                                                            case 37:
                                                            case 41:
                                                            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                                                break;
                                                            case 39:
                                                            case 42:
                                                                break;
                                                            default:
                                                                if (i17 == 0 || i18 <= 1) {
                                                                    return context.getString(z16 ? R.string.w2 : R.string.ya);
                                                                }
                                                                if (z17) {
                                                                    Object[] objArr = {Integer.valueOf(i17)};
                                                                    return z16 ? context.getString(R.string.fis, objArr) : context.getString(R.string.fiu, objArr);
                                                                }
                                                                Object[] objArr2 = {Integer.valueOf(i17), Integer.valueOf(i18)};
                                                                return z16 ? context.getString(R.string.fir, objArr2) : context.getString(R.string.fit, objArr2);
                                                        }
                                                    case 15:
                                                    case 16:
                                                        if (x8.K0(str) && str.equals("album_business_bubble_media_by_coordinate")) {
                                                            if (i17 == 0 || i18 <= 1) {
                                                                return context.getString(R.string.ww);
                                                            }
                                                            return context.getString(R.string.ww) + "(" + i17 + str3 + str2 + ")";
                                                        }
                                                        if (i17 != 0 || i18 <= 1) {
                                                            return context.getString(R.string.fj2);
                                                        }
                                                        return context.getString(R.string.fj2) + "(" + i17 + str3 + str2 + ")";
                                                }
                                            }
                                        }
                                    }
                                    return context.getString(R.string.fj2);
                                }
                            }
                        }
                    }
                    if (i17 == 0 || i18 <= 1) {
                        return context.getString(R.string.ww);
                    }
                    return context.getString(R.string.ww) + "(" + i17 + str3 + str2 + ")";
                }
                if (z26 && j(arrayList, true)) {
                    return context.getString(R.string.fj3) + "(" + i17 + str3 + str2 + ")";
                }
                if (i17 == 0 || i18 <= 1) {
                    return context.getString(R.string.fj2);
                }
                return context.getString(R.string.fj2) + "(" + i17 + str3 + str2 + ")";
            }
            if (i17 == 0 || i18 <= 1) {
                return context.getString(R.string.fj2);
            }
            return context.getString(R.string.fj2) + "(" + i17 + str3 + str2 + ")";
        }
        if (x8.K0(str)) {
        }
        if (i17 != 0) {
        }
        return context.getString(R.string.fj2);
    }

    public static boolean j(ArrayList arrayList, boolean z16) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        int i16 = 0;
        boolean z17 = false;
        boolean z18 = false;
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (galleryItem$MediaItem.o()) {
                z18 = true;
            } else if (galleryItem$MediaItem.getType() == 2) {
                i16++;
                z17 = true;
            }
            if (z17 && z18) {
                break;
            }
            if (i16 > 1) {
                break;
            }
        }
        return z16 ? (z17 && z18) || i16 > 1 : (z17 && z18) || i16 >= 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(long r13, java.lang.String r15, java.lang.String r16, boolean r17, int r18, boolean r19, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r20) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.a0.k(long, java.lang.String, java.lang.String, boolean, int, boolean, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem):void");
    }

    public static boolean l() {
        return j1.u().d().r(y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_enable_vlog, false);
    }

    public static boolean m() {
        return j1.u().d().r(y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_story_enable_vlog, false);
    }

    public static boolean n() {
        int i16 = p0.j().f233543f;
        if (i16 == 4) {
            return l();
        }
        if (i16 == 14 || i16 == 22) {
            return m();
        }
        return false;
    }

    public static void o(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }

    public static void p(AppCompatActivity appCompatActivity, long j16, String str, String str2, boolean z16, int i16, boolean z17) {
        AlbumSelectImageChangeEvent albumSelectImageChangeEvent = new AlbumSelectImageChangeEvent();
        dl.n nVar = albumSelectImageChangeEvent.f51320g;
        nVar.getClass();
        nVar.f213633a = str;
        nVar.getClass();
        nVar.getClass();
        nVar.getClass();
        nVar.getClass();
        nVar.f213634b = p0.j().f233543f;
        albumSelectImageChangeEvent.b(Looper.getMainLooper());
    }

    public static boolean q() {
        return a3.f181960a.getApplicationInfo().targetSdkVersion >= 29;
    }

    public static void r(List list, int i16, int i17) {
        if (i16 > i17) {
            while (i16 > i17) {
                Collections.swap(list, i16, i16 - 1);
                i16--;
            }
        } else {
            while (i16 < i17) {
                int i18 = i16 + 1;
                Collections.swap(list, i16, i18);
                i16 = i18;
            }
        }
    }
}
