package com.tencent.mm.ui.conversation;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import wq4.wc;

/* loaded from: classes7.dex */
public class q4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f195124d;

    public q4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f195124d = enterpriseConversationFmUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f195124d;
        if (enterpriseConversationFmUI.f194407f != null) {
            bu0.x2.Ia().x0(enterpriseConversationFmUI.f194412n);
            TextView textView = (TextView) enterpriseConversationFmUI.f194407f.findViewById(R.id.odf);
            bu0.q qVarIa = bu0.x2.Ia();
            bu0.x2.Ia();
            String strG0 = qVarIa.G0(0);
            if (textView != null && strG0 != null && strG0.length() > 0 && !textView.getText().equals(strG0)) {
                textView.setText(strG0);
            }
            int iO0 = bu0.x2.Ia().O0();
            if (textView != null && iO0 != 0) {
                textView.setTextColor(iO0);
            }
            CdnImageView cdnImageView = (CdnImageView) enterpriseConversationFmUI.f194407f.findViewById(R.id.h6y);
            bu0.x2.Ia().getClass();
            if (bu0.q.f17916g == null) {
                bu0.q.f17916g = new wc();
            }
            String str2 = bu0.q.f17916g.f413282g;
            if (cdnImageView == null || str2 == null || str2.length() <= 0) {
                return;
            }
            cdnImageView.setUrl(str2);
        }
    }
}
