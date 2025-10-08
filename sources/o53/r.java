package o53;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSucceedContactLogStruct;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.SwitchContactDialogCustomView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import o60.x;
import rd5.t0;
import rg0.j1;
import rt.a0;

@cv4.b
/* loaded from: classes.dex */
public class r extends ug0.o {

    /* renamed from: m */
    public ProgressDialog f316695m = null;

    /* renamed from: n */
    public x f316696n;

    public static String Fa() {
        if (!w6.k("wcf://selectrecord/")) {
            w6.v("wcf://selectrecord/");
        }
        return "wcf://selectrecord/";
    }

    public final CharSequence Ca(ArrayList arrayList) {
        CharSequence spannableString = new SpannableString("");
        if (arrayList == null) {
            return spannableString;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            spannableString = TextUtils.concat(spannableString, (CharSequence) it.next());
        }
        return spannableString;
    }

    public final String Ia(String str, String str2) {
        return "FirstSwitchContactTips_" + str + "_" + str2 + "_" + ((String) j1.u().d().l(2, ""));
    }

    public final String Ka(String str, String str2) {
        return "switch_contact_prefs_" + str + "_" + str2 + "_" + ((String) j1.u().d().l(2, ""));
    }

    public final CharSequence Ma(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? new SpannableString("") : charSequence;
    }

    public void Na(Map map, String str, Bundle bundle, WeakReference weakReference, String str2, boolean z16) {
        String str3;
        Iterator it;
        String str4;
        String str5;
        String str6 = str;
        try {
            String string = bundle.getString("local_session");
            boolean z17 = x8.f182599a;
            if (string == null) {
                string = "";
            }
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            String str7 = (String) map.get(str6 + ".window_template.$type");
            int iD1 = x8.D1((String) map.get(".sysmsg.sysmsgtemplate.content_template.succeed_scene"), 0);
            if ("tmpl_type_succeed_contact_window".equals(str7)) {
                String str8 = (String) map.get(str6 + ".window_template.template");
                String str9 = (String) map.get(str6 + ".window_template.tp_username");
                String str10 = (String) map.get(str6 + ".window_template.headimgurl");
                if (!x8.K0(str10)) {
                    ((w) ((a0) n0.c(a0.class))).getClass();
                    if (b1.ma().q0(str9) == null) {
                        q0 q0Var = new q0();
                        q0Var.f66410a = str9;
                        q0Var.f66413d = str10;
                        q0Var.f66411b = 3;
                        q0Var.f66415f = 0;
                        ((w) ((a0) n0.c(a0.class))).getClass();
                        b1.ma().x0(q0Var);
                    }
                }
                String str11 = "switch_contact_prefs";
                if (z16 && a3.f181960a.getSharedPreferences("switch_contact_prefs", 0).getBoolean(Ka(str9, str2), false)) {
                    Ra(str9);
                    return;
                }
                String str12 = (String) map.get(str6 + ".window_template.ticket");
                String str13 = (String) map.get(str6 + ".window_template.antispam_ticket");
                String str14 = (String) map.get(str6 + ".window_template.title");
                String str15 = (String) map.get(str6 + ".window_template.cancel_wording");
                String str16 = (String) map.get(str6 + ".window_template.confirm_wording");
                ArrayList arrayListA = a63.p.a(str8);
                if (arrayListA == null || arrayListA.size() <= 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it5 = arrayListA.iterator();
                String string2 = "";
                String string3 = string2;
                while (true) {
                    str3 = str11;
                    if (!it5.hasNext()) {
                        break;
                    }
                    a63.o oVar = (a63.o) it5.next();
                    if (oVar == null || (str4 = oVar.f1449b) == null) {
                        it = it5;
                    } else {
                        int i16 = oVar.f1448a;
                        if (i16 == 0) {
                            x90.x xVar = (x90.x) n0.c(x90.x.class);
                            it = it5;
                            Context context = a3.f181960a;
                            ((w90.e) xVar).getClass();
                            arrayList.add(new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4)));
                        } else {
                            it = it5;
                            if (i16 == 1) {
                                int i17 = 0;
                                while (true) {
                                    String str17 = str6 + ".window_template.link_list.link";
                                    if (i17 != 0) {
                                        str17 = str17 + i17;
                                    }
                                    if (x8.K0((String) map.get(str17))) {
                                        break;
                                    }
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(str17);
                                    String str18 = str16;
                                    sb6.append(".$name");
                                    String str19 = (String) map.get(sb6.toString());
                                    StringBuilder sb7 = new StringBuilder();
                                    sb7.append(str17);
                                    String str20 = str15;
                                    sb7.append(".$type");
                                    String str21 = (String) map.get(sb7.toString());
                                    String str22 = str4;
                                    String str23 = str14;
                                    if (str4.equals(str19) && "link_plain".equals(str21)) {
                                        arrayList.add(Ma((CharSequence) map.get(str17 + ".plain")));
                                    }
                                    if ("company".equals(str19) && "link_userdescid".equals(str21)) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(str17);
                                        str5 = str13;
                                        sb8.append(".userdesc");
                                        string3 = Ma((CharSequence) map.get(sb8.toString())).toString();
                                    } else {
                                        str5 = str13;
                                    }
                                    if ("nickname".equals(str19) && "link_plain".equals(str21)) {
                                        string2 = Ma((CharSequence) map.get(str17 + ".plain")).toString();
                                    }
                                    i17++;
                                    str6 = str;
                                    str4 = str22;
                                    str16 = str18;
                                    str15 = str20;
                                    str14 = str23;
                                    str13 = str5;
                                }
                            }
                        }
                    }
                    str6 = str;
                    str11 = str3;
                    it5 = it;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                }
                String str24 = str13;
                String str25 = str14;
                String str26 = str15;
                String str27 = str16;
                if (!z16) {
                    if (a3.f181960a.getSharedPreferences(str3, 0).getBoolean(Ia(str9, str2), true)) {
                        a3.f181960a.getSharedPreferences(str3, 0).edit().putBoolean(Ia(str9, str2), false).commit();
                        OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct = new OpenIMSucceedContactLogStruct();
                        openIMSucceedContactLogStruct.p(string);
                        openIMSucceedContactLogStruct.q(str2);
                        openIMSucceedContactLogStruct.f56878f = 1L;
                        openIMSucceedContactLogStruct.f56879g = 1L;
                        openIMSucceedContactLogStruct.f56880h = 1L;
                        openIMSucceedContactLogStruct.k();
                        Pa((Context) weakReference.get(), string, Ca(arrayList).toString(), str9, str12, str24, string2, string3, str2, str25, str26, str27);
                        return;
                    }
                    return;
                }
                if (iD1 == 1) {
                    OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct2 = new OpenIMSucceedContactLogStruct();
                    openIMSucceedContactLogStruct2.p(string);
                    openIMSucceedContactLogStruct2.q(str2);
                    openIMSucceedContactLogStruct2.f56878f = 1L;
                    openIMSucceedContactLogStruct2.f56879g = 1L;
                    openIMSucceedContactLogStruct2.f56880h = 3L;
                    openIMSucceedContactLogStruct2.k();
                } else if (iD1 == 0) {
                    OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct3 = new OpenIMSucceedContactLogStruct();
                    openIMSucceedContactLogStruct3.p(string);
                    openIMSucceedContactLogStruct3.q(str2);
                    openIMSucceedContactLogStruct3.f56878f = 1L;
                    openIMSucceedContactLogStruct3.f56879g = 1L;
                    openIMSucceedContactLogStruct3.f56880h = 2L;
                    openIMSucceedContactLogStruct3.k();
                }
                Pa((Context) weakReference.get(), string, Ca(arrayList).toString(), str9, str12, str24, string2, string3, str2, str25, str26, str27);
            }
        } catch (Throwable unused) {
        }
    }

    public void Pa(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        r1 r1Var = new r1(context);
        SwitchContactDialogCustomView switchContactDialogCustomView = new SwitchContactDialogCustomView(context, null);
        if (x8.K0(str9)) {
            switchContactDialogCustomView.setTilte(context.getString(R.string.hfi));
        } else {
            switchContactDialogCustomView.setTilte(str9);
        }
        switchContactDialogCustomView.setContent(str2);
        switchContactDialogCustomView.setDesc(str6);
        switchContactDialogCustomView.setSubDesc("@" + str7);
        switchContactDialogCustomView.setPhoto(str3);
        switchContactDialogCustomView.setOnPhotoOnClick(new n(this, str3, str5, context));
        String string = x8.K0(str10) ? context.getString(R.string.hff) : str10;
        String string2 = x8.K0(str11) ? context.getString(R.string.hfh) : str11;
        r1Var.d(switchContactDialogCustomView);
        r1Var.n(string2);
        r1Var.j(string);
        r1Var.c(new o(this, str, str8), new q(this, str3, str, str8, str4, context));
        r1Var.o();
    }

    public void Ra(String str) {
        m2.j("MicroMsg.PluginMessenger", "startChattingUI userName: " + str, null);
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("Chat_Mode", 1);
        oq4.l.u(a3.f181960a, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
    }

    @Override // ug0.o
    public void ma(Context context) {
        ((t0) t0.f344539d).j(new m(this), 60000L);
    }
}
