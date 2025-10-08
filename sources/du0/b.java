package du0;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import uw0.f;

/* loaded from: classes13.dex */
public final class b implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f216043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f216044e;

    public b(e eVar, int i16) {
        this.f216043d = eVar;
        this.f216044e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) intent.getParcelableExtra("key_data");
            boolean booleanExtra = intent.getBooleanExtra("key_status_subscribed", false);
            if (subscribeMsgTmpItem == null) {
                return;
            }
            e eVar = this.f216043d;
            eVar.getClass();
            SubscribeMsgSettingData subscribeMsgSettingData = eVar.f216050d;
            if (subscribeMsgSettingData != null) {
                Iterator it = subscribeMsgSettingData.f67716f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) it.next();
                    if (TextUtils.equals(subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem2.f67683f)) {
                        subscribeMsgTmpItem2.f67687m = booleanExtra ? 1 : 0;
                        subscribeMsgTmpItem.f67687m = booleanExtra ? 1 : 0;
                        break;
                    }
                }
            }
            qw0.d dVar = eVar.f340553a;
            if (dVar == null) {
                o.o("view");
                throw null;
            }
            f fVar = ((BizSubscribeMsgManagerUI) dVar).f67732g;
            if (fVar != null) {
                fVar.notifyItemChanged(this.f216044e);
            }
            m2.j("MicroMsg.BizSubscribeMsgSettingPagePresenter", "goDetailUI  mmSetOnActivityResultCallback", null);
        }
    }
}
