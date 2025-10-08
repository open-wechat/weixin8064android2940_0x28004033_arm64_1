package com.tencent.mm.pluginsdk.ui.chat;

import android.text.Editable;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FullScreenSeqAutoCompleteStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class h8 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f180037c = ph5.c1.j(new oh5.l('(', ")"), new oh5.l('\uff08', "\uff09"), new oh5.l('\u3010', "\u3011"), new oh5.l('<', ">"));

    /* renamed from: d, reason: collision with root package name */
    public static final List f180038d = ph5.c0.i(".", ".", "\u3001", ")", "\uff09", "\u3011");

    /* renamed from: a, reason: collision with root package name */
    public final ChatFooter f180039a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f180040b;

    public h8(ChatFooter chatFooter) {
        kotlin.jvm.internal.o.g(chatFooter, "chatFooter");
        this.f180039a = chatFooter;
    }

    public static final boolean a(h8 h8Var, int i16, d55.g gVar) {
        f8 f8VarB;
        if (i16 != 0) {
            h8Var.getClass();
            if (i16 != 1) {
                return false;
            }
            kotlin.jvm.internal.o.g(gVar, "<this>");
            if (kotlin.jvm.internal.o.b(gVar.getTag(R.id.bkv), Boolean.TRUE)) {
                gVar.setTag(R.id.bkv, Boolean.FALSE);
                return false;
            }
            int selectionStart = gVar.getSelectionStart();
            Editable text = gVar.getText();
            if (text == null || wk5.n0.K(text)) {
                f8VarB = f8.f180002j;
            } else {
                String strT = wk5.i0.t(text.subSequence(0, selectionStart).toString(), "\u200b", "", false, 4, null);
                if (strT.charAt(strT.length() - 1) != '\n') {
                    f8VarB = f8.f180002j;
                } else {
                    String strSubstring = strT.substring(0, strT.length() - 1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    f8VarB = h8Var.b(strSubstring);
                }
            }
            if (!(!wk5.n0.K((String) ((oh5.n) f8VarB.f180011i).getValue()))) {
                return false;
            }
            try {
                StringBuilder sb6 = new StringBuilder();
                Character ch6 = f8VarB.f180004b;
                if (ch6 != null) {
                    sb6.append(ch6.charValue());
                }
                sb6.append((String) ((oh5.n) f8VarB.f180011i).getValue());
                String str = f8VarB.f180005c;
                if (str != null) {
                    sb6.append(str);
                }
                if (f8VarB.f180008f) {
                    sb6.append(" ");
                }
                text.insert(selectionStart, sb6);
                int i17 = !h8Var.f180040b ? 1 : 0;
                String strA = f8VarB.a();
                FullScreenSeqAutoCompleteStruct fullScreenSeqAutoCompleteStruct = new FullScreenSeqAutoCompleteStruct();
                fullScreenSeqAutoCompleteStruct.f55431d = 2;
                fullScreenSeqAutoCompleteStruct.f55432e = fullScreenSeqAutoCompleteStruct.b("CompleteSeq", strA, true);
                fullScreenSeqAutoCompleteStruct.f55433f = i17;
                String strN = fullScreenSeqAutoCompleteStruct.n();
                kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                com.tencent.mm.sdk.platformtools.m2.j("SAInputReporter", "report%s %s", 27027, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
                fullScreenSeqAutoCompleteStruct.k();
                if (!h8Var.f180040b) {
                    h8Var.f180040b = true;
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("ChatFooterKtHelper", th6, "edt insert err", new Object[0]);
                return false;
            }
        } else {
            if (!h8Var.d(gVar)) {
                return false;
            }
            gVar.setTag(R.id.bkv, Boolean.TRUE);
        }
        return true;
    }

    public final f8 b(CharSequence charSequence) {
        String str;
        if (charSequence == null || wk5.n0.K(charSequence)) {
            return f8.f180002j;
        }
        String string = charSequence.toString();
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i16 = length - 1;
                if (charSequence.charAt(length) == '\u200b') {
                    break;
                }
                if (i16 < 0) {
                    break;
                }
                length = i16;
            }
            length = -1;
        } else {
            length = -1;
        }
        if (length == -1) {
            length = charSequence.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i17 = length - 1;
                    if (charSequence.charAt(length) == '\n') {
                        break;
                    }
                    if (i17 < 0) {
                        break;
                    }
                    length = i17;
                }
                length = -1;
            } else {
                length = -1;
            }
        }
        int i18 = length != -1 ? length + 1 : 0;
        Character chValueOf = string.length() > i18 ? Character.valueOf(string.charAt(i18)) : null;
        Map map = f180037c;
        if (map.containsKey(chValueOf)) {
            str = (String) map.get(chValueOf);
            i18++;
        } else {
            chValueOf = null;
            str = null;
        }
        if (i18 == -1) {
            return f8.f180002j;
        }
        if (str != null) {
            return c(i18, string, chValueOf, str);
        }
        Iterator it = f180038d.iterator();
        while (it.hasNext()) {
            f8 f8VarC = c(i18, string, null, (String) it.next());
            if (!wk5.n0.K((String) ((oh5.n) f8VarC.f180011i).getValue())) {
                return f8VarC;
            }
        }
        return c(i18, string, null, null);
    }

    public final f8 c(int i16, String str, Character ch6, String str2) {
        kotlin.jvm.internal.o.g(str, "str");
        int I = str2 != null ? wk5.n0.I(str, str2, i16, false, 4, null) : i16 + 1;
        if (I == -1 || i16 >= I || str.length() < I) {
            f8 f8Var = f8.f180002j;
            return f8.f180002j;
        }
        String string = str.subSequence(i16, I).toString();
        if (ch6 != null) {
            i16--;
        }
        int i17 = i16;
        boolean z16 = false;
        int length = I + (str2 != null ? str2.length() : 0);
        if (str.length() > length && str.charAt(length) == ' ') {
            z16 = true;
        }
        boolean z17 = z16;
        int i18 = length + (z17 ? 1 : 0);
        return new f8(string, ch6, str2, i17, i18, z17, str.length() > i18 ? Character.valueOf(str.charAt(i18)) : null);
    }

    public final boolean d(d55.g edt) {
        int i16;
        kotlin.jvm.internal.o.g(edt, "edt");
        int selectionStart = edt.getSelectionStart();
        Editable text = edt.getText();
        kotlin.jvm.internal.o.d(text);
        f8 f8VarB = b(text.subSequence(0, selectionStart).toString());
        if ((!wk5.n0.K((String) ((oh5.n) f8VarB.f180011i).getValue())) && (i16 = f8VarB.f180007e) == selectionStart) {
            try {
                text.delete(f8VarB.f180006d, i16);
                return true;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("ChatFooterKtHelper", th6, "edt delete err", new Object[0]);
            }
        }
        return false;
    }
}
