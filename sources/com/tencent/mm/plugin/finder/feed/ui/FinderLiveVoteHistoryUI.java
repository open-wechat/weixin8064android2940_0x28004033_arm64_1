package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.l62;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVoteHistoryUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public ap2.z f103653s;

    /* renamed from: t, reason: collision with root package name */
    public String f103654t;

    /* renamed from: u, reason: collision with root package name */
    public int f103655u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f103656v;

    /* renamed from: w, reason: collision with root package name */
    public l62 f103657w;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ank;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        LinkedList list;
        super.onCreate(bundle);
        int color = getResources().getColor(R.color.f35332c);
        setNavigationbarColor(color);
        setActionbarColor(color);
        getWindow().setStatusBarColor(color);
        setMMTitle(getResources().getString(R.string.ejp));
        setMMTitleColor(getResources().getColor(R.color.FG_0));
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35330a));
        setBackBtn(new kd(this));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.p9r);
        TextView textView = (TextView) findViewById(R.id.p9b);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        ap2.z zVar = new ap2.z();
        this.f103653s = zVar;
        wxRecyclerView.setAdapter(zVar);
        String stringExtra = getIntent().getStringExtra("finderlivedetailparamusername");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103654t = stringExtra;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("finderlivehistoryparamvotinginfo");
        if (byteArrayExtra != null) {
            l62 l62Var = new l62();
            try {
                l62Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                l62Var = null;
            }
            this.f103657w = l62Var;
            this.f103656v = l62Var != null ? l62Var.getByteString(1) : null;
            l62 l62Var2 = this.f103657w;
            this.f103655u = l62Var2 != null ? l62Var2.getInteger(2) : 0;
            l62 l62Var3 = this.f103657w;
            if (((l62Var3 == null || (list = l62Var3.getList(0)) == null) ? 0 : list.size()) <= 0) {
                wxRecyclerView.setVisibility(8);
                textView.setVisibility(0);
            } else {
                ap2.z zVar2 = this.f103653s;
                if (zVar2 != null) {
                    l62 l62Var4 = this.f103657w;
                    list = l62Var4 != null ? l62Var4.getList(0) : null;
                    ArrayList arrayList = zVar2.f8584d;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                        zVar2.notifyDataSetChanged();
                    }
                }
                ap2.z zVar3 = this.f103653s;
                if (zVar3 != null) {
                    zVar3.f8585e = new hd(this);
                }
                wxRecyclerView.f(new jd(this));
            }
            list = oh5.f0.f319900a;
        }
        if (list == null) {
            wxRecyclerView.setVisibility(8);
            textView.setVisibility(0);
        }
    }
}
