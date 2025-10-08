package bh3;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.MailAttachListLinearLayout;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f15981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f15982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g4 f15983f;

    public e4(g4 g4Var, Bundle bundle, String str) {
        this.f15983f = g4Var;
        this.f15981d = bundle;
        this.f15982e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        g4 g4Var = this.f15983f;
        g4Var.f16009d.f145715i.setVisibility(8);
        Bundle bundle = this.f15981d;
        int i16 = bundle.getInt("err_type");
        int i17 = bundle.getInt("err_code");
        String string = bundle.getString("err_msg");
        String str2 = "MicroMsg.ReadMailUI";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReadMailUI", "mailId %s, errType %d, errCode %d, errMsg %s", this.f15982e, Integer.valueOf(i16), Integer.valueOf(i17), string);
        int i18 = 0;
        if (i16 != 0 || i17 != 0) {
            if (x8.K0(string)) {
                string = g4Var.f16009d.getString(R.string.hke);
            }
            co.a.makeText(g4Var.f16009d, string, 1).show();
            g4Var.f16009d.f145716m.setVisibility(0);
            return;
        }
        xg3.b0 b0Var = g4Var.f16009d.f145713g;
        b0Var.getClass();
        b0Var.f423402i = bundle.getString("mail_content");
        b0Var.f423400g = bundle.getParcelableArrayList("mail_normal_attach");
        b0Var.f423401h = bundle.getParcelableArrayList("mail_big_attach");
        b0Var.f423403j = (Bundle) bundle.getParcelable("mail_cookie");
        String str3 = g4Var.f16009d.f145713g.f423402i;
        String str4 = "<html style=\"margin-top:" + ReadMailUI.T + "px\">" + g4Var.f16009d.f145713g.f423402i + "</html>";
        g4Var.f16009d.f145714h.loadDataWithBaseURL(xg3.k0.c() + "?pageWidth=" + ReadMailUI.S, str4, "text/html", ProtocolPackage.ServerEncoding, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = g4Var.f16009d.f145713g.f423400g;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        ArrayList arrayList3 = g4Var.f16009d.f145713g.f423401h;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        if (arrayList.isEmpty()) {
            str = "MicroMsg.ReadMailUI";
            g4Var.f16009d.f145725v.setVisibility(8);
        } else {
            g4Var.f16009d.f145725v.setVisibility(0);
            ((TextView) g4Var.f16009d.findViewById(R.id.ljv)).setText(g4Var.f16009d.getString(R.string.hro, Integer.valueOf(arrayList.size())));
            g4Var.f16009d.f145726w.removeAllViews();
            MailAttachListLinearLayout mailAttachListLinearLayout = g4Var.f16009d.f145726w;
            mailAttachListLinearLayout.getClass();
            int i19 = 0;
            while (i19 < arrayList.size()) {
                View viewInflate = View.inflate(mailAttachListLinearLayout.f145677d, R.layout.ccb, null);
                Bundle bundle2 = (Bundle) arrayList.get(i19);
                if (i19 == arrayList.size() - 1) {
                    viewInflate.setBackgroundResource(R.drawable.ana);
                } else {
                    viewInflate.setBackgroundResource(R.drawable.an_);
                }
                mailAttachListLinearLayout.addView(viewInflate);
                String string2 = bundle2.getString("attach_name", "");
                ((ArrayList) mailAttachListLinearLayout.f145678e).add(string2);
                int i26 = bundle2.getInt("attach_size", i18);
                ((TextView) viewInflate.findViewById(R.id.ljx)).setText(string2);
                ((TextView) viewInflate.findViewById(R.id.ljz)).setText(x8.e0(i26));
                viewInflate.setOnClickListener(new s2(mailAttachListLinearLayout, string2, bundle2.getString("attach_fileId", ""), i26, bundle2.getString("attach_download_url", "")));
                ((ImageView) viewInflate.findViewById(R.id.ljw)).setImageResource(qo4.w.b(string2));
                i19++;
                str2 = str2;
                i18 = 0;
            }
            str = str2;
        }
        ReadMailUI readMailUI = g4Var.f16009d;
        xg3.b0 b0Var2 = readMailUI.f145713g;
        readMailUI.getClass();
        com.tencent.xweb.d.g().c();
        if (b0Var2.f423403j == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "cookie is null", null);
            return;
        }
        com.tencent.xweb.d.g().b(xg3.k0.c(), "xm_skey=" + b0Var2.f423403j.getString("cookie_xmail_skey"));
        com.tencent.xweb.d.g().b(xg3.k0.c(), "xm_uin=" + b0Var2.f423403j.getLong("cookie_xmail_uin"));
        com.tencent.xweb.d.g().b(xg3.k0.c(), "xm_sid=" + b0Var2.f423403j.getString("cookie_xmail_sid"));
        com.tencent.xweb.d.g().flush();
    }
}
