package qw0;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f340556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f340557e;

    public g(i iVar, int i16) {
        this.f340556d = iVar;
        this.f340557e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        i iVar = this.f340556d;
        if (i16 == iVar.f340561b && i17 == -1) {
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) intent.getParcelableExtra("key_data");
            boolean booleanExtra = intent.getBooleanExtra("key_status_subscribed", false);
            if (subscribeMsgTmpItem == null) {
                return;
            }
            iVar.h(subscribeMsgTmpItem);
            iVar.j(!booleanExtra ? 5 : subscribeMsgTmpItem.f67698x ? 4 : 3);
            iVar.f340564e = true;
            SubscribeMsgSettingData subscribeMsgSettingData = iVar.f340563d;
            o.d(subscribeMsgSettingData);
            Iterator it = subscribeMsgSettingData.f67716f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) it.next();
                if (TextUtils.equals(subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem2.f67683f)) {
                    subscribeMsgTmpItem2.f67687m = booleanExtra ? 1 : 0;
                    subscribeMsgTmpItem2.f67695u = subscribeMsgTmpItem.f67695u;
                    subscribeMsgTmpItem2.f67698x = subscribeMsgTmpItem.f67698x;
                    break;
                }
            }
            d dVar = iVar.f340553a;
            if (dVar == null) {
                o.o("view");
                throw null;
            }
            uw0.f fVar = ((BizSubscribeMsgManagerUI) dVar).f67732g;
            if (fVar != null) {
                fVar.notifyItemChanged(this.f340557e);
            }
            m2.j("MicroMsg.WxaSubscribeMsgSettingPagePresenter", "goDetailUI  mmSetOnActivityResultCallback", null);
        }
    }
}
