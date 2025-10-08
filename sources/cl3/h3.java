package cl3;

import android.text.Editable;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgResendUI;
import com.tencent.mm.storage.i8;
import nt0.kc;
import wq4.b20;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class h3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgResendUI f24837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f24838e;

    public h3(RepairerMsgResendUI repairerMsgResendUI, i8 i8Var) {
        this.f24837d = repairerMsgResendUI;
        this.f24838e = i8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Editable text;
        String string;
        Editable text2;
        String string2;
        Editable text3;
        String string3;
        Editable text4;
        String string4;
        Editable text5;
        Editable text6;
        String string5;
        Editable text7;
        Editable text8;
        Editable text9;
        String string6;
        Editable text10;
        String string7;
        Editable text11;
        String string8;
        Editable text12;
        String string9;
        Editable text13;
        Editable text14;
        Editable text15;
        String string10;
        Editable text16;
        Editable text17;
        a3[] a3VarArr = a3.f24749d;
        if (i16 == 0) {
            RepairerMsgResendUI repairerMsgResendUI = this.f24837d;
            int i17 = RepairerMsgResendUI.i;
            repairerMsgResendUI.M6();
            return;
        }
        if (i16 == 1) {
            EditText editText = (EditText) this.f24837d.g.get("createTime");
            if (editText != null) {
                editText.setText(String.valueOf(kc.c()));
                return;
            }
            return;
        }
        if (i16 == 2) {
            b20 b20Var = new b20();
            b20Var.f395256d = 5;
            wq4.b4 b4Var = new wq4.b4();
            oh5 oh5Var = new oh5();
            EditText editText2 = (EditText) this.f24837d.g.get("fromUser");
            oh5Var.f406577d = (editText2 == null || (text17 = editText2.getText()) == null) ? null : text17.toString();
            oh5Var.f406578e = true;
            b4Var.f395284e = oh5Var;
            oh5 oh5Var2 = new oh5();
            EditText editText3 = (EditText) this.f24837d.g.get("toUser");
            oh5Var2.f406577d = (editText3 == null || (text16 = editText3.getText()) == null) ? null : text16.toString();
            oh5Var2.f406578e = true;
            b4Var.f395285f = oh5Var2;
            EditText editText4 = (EditText) this.f24837d.g.get("msgSvrId");
            b4Var.f395294r = (editText4 == null || (text15 = editText4.getText()) == null || (string10 = text15.toString()) == null) ? 0L : Long.parseLong(string10);
            EditText editText5 = (EditText) this.f24837d.g.get("msgSource");
            b4Var.f395292p = (editText5 == null || (text14 = editText5.getText()) == null) ? null : text14.toString();
            oh5 oh5Var3 = new oh5();
            EditText editText6 = (EditText) this.f24837d.g.get("msgContent");
            oh5Var3.f406577d = (editText6 == null || (text13 = editText6.getText()) == null) ? null : text13.toString();
            oh5Var3.f406578e = true;
            b4Var.f395287h = oh5Var3;
            EditText editText7 = (EditText) this.f24837d.g.get("msgSeq");
            b4Var.f395295s = (editText7 == null || (text12 = editText7.getText()) == null || (string9 = text12.toString()) == null) ? 0 : Integer.parseInt(string9);
            EditText editText8 = (EditText) this.f24837d.g.get("msgType");
            b4Var.f395286g = (editText8 == null || (text11 = editText8.getText()) == null || (string8 = text11.toString()) == null) ? 0 : Integer.parseInt(string8);
            EditText editText9 = (EditText) this.f24837d.g.get("msgStatus");
            b4Var.f395288i = (editText9 == null || (text10 = editText9.getText()) == null || (string7 = text10.toString()) == null) ? 0 : Integer.parseInt(string7);
            EditText editText10 = (EditText) this.f24837d.g.get("imgStatus");
            b4Var.f395289m = (editText10 == null || (text9 = editText10.getText()) == null || (string6 = text9.toString()) == null) ? 0 : Integer.parseInt(string6);
            nh5 nh5Var = new nh5();
            nh5Var.d(b4Var.toByteArray());
            b20Var.f395257e = nh5Var;
            ((rd5.t0) rd5.t0.f344539d).k(new e3(b20Var), 5000L, dv0.j2.f216355f);
            Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "5\u79d2\u540e\u5c06\u63a8\u9001\u8be5\u6761\u6d88\u606f!", 0).show();
            this.f24837d.finish();
            return;
        }
        if (i16 == 3) {
            i8 i8Var = this.f24838e;
            if (!(i8Var != null && i8Var.getType() == 43)) {
                Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u5f53\u524d\u6d88\u606f\u4e0d\u662f\u89c6\u9891\u6d88\u606f!", 0).show();
                return;
            }
            RepairerMsgResendUI repairerMsgResendUI2 = this.f24837d;
            int i18 = RepairerMsgResendUI.i;
            aw0.t2 t2VarG = ((aw0.u2) ((hb0.u0) ((oh5.n) repairerMsgResendUI2.h).getValue())).g(this.f24838e.I0());
            if (t2VarG != null) {
                String strG = t2VarG.g();
                if (!(strG == null || strG.length() == 0)) {
                    String strG2 = t2VarG.g();
                    String strC = aw0.t2.c(t2VarG.g());
                    if (!(strC == null || strC.length() == 0)) {
                        String strG3 = t2VarG.g();
                        kotlin.jvm.internal.o.f(strG3, "getRecvXml(...)");
                        kotlin.jvm.internal.o.d(strC);
                        strG2 = wk5.i0.r(strG3, strC, this.f24837d.e, false);
                    }
                    b20 b20Var2 = new b20();
                    b20Var2.f395256d = 5;
                    wq4.b4 b4Var2 = new wq4.b4();
                    b4Var2.f395291o = (int) (kc.c() - 2592000000L);
                    oh5 oh5Var4 = new oh5();
                    EditText editText11 = (EditText) this.f24837d.g.get("fromUser");
                    oh5Var4.f406577d = (editText11 == null || (text8 = editText11.getText()) == null) ? null : text8.toString();
                    oh5Var4.f406578e = true;
                    b4Var2.f395284e = oh5Var4;
                    oh5 oh5Var5 = new oh5();
                    EditText editText12 = (EditText) this.f24837d.g.get("toUser");
                    oh5Var5.f406577d = (editText12 == null || (text7 = editText12.getText()) == null) ? null : text7.toString();
                    oh5Var5.f406578e = true;
                    b4Var2.f395285f = oh5Var5;
                    EditText editText13 = (EditText) this.f24837d.g.get("msgSvrId");
                    b4Var2.f395294r = (editText13 == null || (text6 = editText13.getText()) == null || (string5 = text6.toString()) == null) ? 0L : Long.parseLong(string5);
                    EditText editText14 = (EditText) this.f24837d.g.get("msgSource");
                    b4Var2.f395292p = (editText14 == null || (text5 = editText14.getText()) == null) ? null : text5.toString();
                    oh5 oh5Var6 = new oh5();
                    oh5Var6.f406577d = strG2;
                    oh5Var6.f406578e = true;
                    b4Var2.f395287h = oh5Var6;
                    EditText editText15 = (EditText) this.f24837d.g.get("msgSeq");
                    b4Var2.f395295s = (editText15 == null || (text4 = editText15.getText()) == null || (string4 = text4.toString()) == null) ? 0 : Integer.parseInt(string4);
                    EditText editText16 = (EditText) this.f24837d.g.get("msgType");
                    b4Var2.f395286g = (editText16 == null || (text3 = editText16.getText()) == null || (string3 = text3.toString()) == null) ? 0 : Integer.parseInt(string3);
                    EditText editText17 = (EditText) this.f24837d.g.get("msgStatus");
                    b4Var2.f395288i = (editText17 == null || (text2 = editText17.getText()) == null || (string2 = text2.toString()) == null) ? 0 : Integer.parseInt(string2);
                    EditText editText18 = (EditText) this.f24837d.g.get("imgStatus");
                    b4Var2.f395289m = (editText18 == null || (text = editText18.getText()) == null || (string = text.toString()) == null) ? 0 : Integer.parseInt(string);
                    nh5 nh5Var2 = new nh5();
                    nh5Var2.d(b4Var2.toByteArray());
                    b20Var2.f395257e = nh5Var2;
                    ((rd5.t0) rd5.t0.f344539d).k(new g3(b20Var2), 5000L, dv0.j2.f216355f);
                    Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "5\u79d2\u540e\u5c06\u63a8\u9001\u89c6\u9891\u8fc7\u671f\u6d88\u606f!", 0).show();
                    this.f24837d.finish();
                    return;
                }
            }
            Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u672a\u627e\u5230\u89c6\u9891\u4fe1\u606f\u6216 recvXml \u4e3a\u7a7a!", 0).show();
        }
    }
}
