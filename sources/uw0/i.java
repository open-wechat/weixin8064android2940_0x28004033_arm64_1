package uw0;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.msgsubscription.ui.MaxRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizSubscribeMsgManagerUI f376322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgSettingData f376323e;

    public i(BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI, SubscribeMsgSettingData subscribeMsgSettingData) {
        this.f376322d = bizSubscribeMsgManagerUI;
        this.f376323e = subscribeMsgSettingData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI = this.f376322d;
        if (bizSubscribeMsgManagerUI.isFinishing()) {
            return;
        }
        int i16 = BizSubscribeMsgManagerUI.f67729o;
        SubscribeMsgSettingData subscribeMsgSettingData = this.f376323e;
        m2.j("MicroMsg.BizSubscribeMsgManagerUI", "updateResult %d, isOpened: %b", Integer.valueOf(subscribeMsgSettingData.f67716f.size()), Boolean.valueOf(subscribeMsgSettingData.f67715e));
        MaxRecyclerView maxRecyclerView = bizSubscribeMsgManagerUI.f67735m;
        if (maxRecyclerView == null) {
            kotlin.jvm.internal.o.o("subscribeMsgList");
            throw null;
        }
        maxRecyclerView.setVisibility(subscribeMsgSettingData.f67716f.isEmpty() ^ true ? 0 : 8);
        MaxRecyclerView maxRecyclerView2 = (MaxRecyclerView) bizSubscribeMsgManagerUI.findViewById(R.id.nra);
        if (maxRecyclerView2 != null) {
            maxRecyclerView2.setVisibility(0);
        }
        boolean z16 = subscribeMsgSettingData.f67715e;
        List<SubscribeMsgTmpItem> list = subscribeMsgSettingData.f67716f;
        MMSwitchBtn mMSwitchBtn = bizSubscribeMsgManagerUI.f67733h;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(z16);
        }
        LinearLayout linearLayout = bizSubscribeMsgManagerUI.f67736n;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("ll");
            throw null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(bizSubscribeMsgManagerUI.getResources().getString(R.string.aki));
        sb6.append(',');
        sb6.append(z16 ? bizSubscribeMsgManagerUI.getResources().getString(R.string.akg) : bizSubscribeMsgManagerUI.getResources().getString(R.string.akd));
        linearLayout.setContentDescription(sb6.toString());
        f fVar = bizSubscribeMsgManagerUI.f67732g;
        if (fVar != null) {
            String value = bizSubscribeMsgManagerUI.f67731f;
            kotlin.jvm.internal.o.g(value, "value");
            fVar.f376311i = value;
        }
        f fVar2 = bizSubscribeMsgManagerUI.f67732g;
        if (fVar2 != null) {
            kotlin.jvm.internal.o.g(list, "list");
            ArrayList arrayList = fVar2.f376306d;
            arrayList.clear();
            if (!list.isEmpty()) {
                Collections.sort(list, fVar2.f376310h);
                boolean z17 = false;
                boolean z18 = false;
                for (SubscribeMsgTmpItem subscribeMsgTmpItem : list) {
                    if (subscribeMsgTmpItem.f67700z == 1) {
                        if (!z18) {
                            arrayList.add(new e(fVar2, fVar2.v(bizSubscribeMsgManagerUI, fVar2.f376309g)));
                            z18 = true;
                        }
                    } else if (!z17) {
                        arrayList.add(new e(fVar2, fVar2.v(bizSubscribeMsgManagerUI, 0)));
                        z17 = true;
                    }
                    arrayList.add(new c(fVar2, subscribeMsgTmpItem));
                }
            }
        }
        bizSubscribeMsgManagerUI.L6(z16);
    }
}
