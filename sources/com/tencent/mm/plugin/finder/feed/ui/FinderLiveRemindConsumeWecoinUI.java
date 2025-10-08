package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.gl4;
import wq4.kf1;
import wq4.q02;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveRemindConsumeWecoinUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/gc", "com/tencent/mm/plugin/finder/feed/ui/hc", "com/tencent/mm/plugin/finder/feed/ui/ic", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveRemindConsumeWecoinUI extends MMLiveFinderUI {

    /* renamed from: s */
    public final LinkedList f103622s;

    /* renamed from: t */
    public final gc f103623t;

    public FinderLiveRemindConsumeWecoinUI() {
        LinkedList linkedList = new LinkedList();
        this.f103622s = linkedList;
        this.f103623t = new gc(this, linkedList);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103633s() {
        return "FinderLiveMoreOptionSettingUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ay5;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.eco);
        getController().y0(getResources().getString(R.string.hh9), new jc(this));
        setBackBtnVisible(false);
        addTextOptionMenu(0, getString(R.string.v5), new kc(this), null, com.tencent.mm.ui.xa.GREEN);
        View viewFindViewById = findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        gc gcVar = this.f103623t;
        recyclerView.setAdapter(gcVar);
        qb2.t8 t8VarA = qb2.t8.f334955b.a(getIntent());
        q02 q02Var = t8VarA != null ? t8VarA.f334957a : null;
        if (q02Var != null) {
            LinkedList linkedList = this.f103622s;
            linkedList.clear();
            kf1 kf1Var = (kf1) q02Var.getCustom(2);
            long j16 = kf1Var != null ? kf1Var.getLong(1) : 0L;
            LinkedList<gl4> list = q02Var.getList(1);
            if (list != null) {
                for (gl4 gl4Var : list) {
                    linkedList.add(new hc(gl4Var.getLong(0), j16 == gl4Var.getLong(0)));
                }
            }
            gcVar.notifyDataSetChanged();
        }
    }
}
