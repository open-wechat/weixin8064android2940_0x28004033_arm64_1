package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI39;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class OccupyFinderUI39 extends MMLiveFinderUI {

    /* renamed from: z */
    public static final /* synthetic */ int f103882z = 0;

    /* renamed from: s */
    public final oh5.g f103883s = oh5.h.a(new pn(this));

    /* renamed from: t */
    public final oh5.g f103884t = oh5.h.a(new in(this));

    /* renamed from: u */
    public final oh5.g f103885u = oh5.h.a(new fn(this));

    /* renamed from: v */
    public LinkedList f103886v = new LinkedList();

    /* renamed from: w */
    public final od2.k8 f103887w;

    /* renamed from: x */
    public com.tencent.mm.ui.tools.z3 f103888x;

    /* renamed from: y */
    public boolean f103889y;

    public OccupyFinderUI39() {
        od2.k8 k8Var = new od2.k8(this);
        k8Var.f318341g = new dn(this);
        this.f103887w = k8Var;
    }

    public final Object U6(int i16, LinkedList linkedList, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        new g32.s1(i16, np2.c.e(this), linkedList).j().K(new hn(nVar, this, i16));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final MMEditText V6() {
        Object value = ((oh5.n) this.f103884t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MMEditText) value;
    }

    public final void W6(String str, String str2, String str3) {
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc(str, str2, ph5.b1.d(new oh5.l("sensitive_word", str3)));
    }

    public final void X6(int i16) {
        oh5.g gVar = this.f103885u;
        if (i16 <= 0) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((TextView) value).setVisibility(4);
        } else {
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setVisibility(0);
            Object value3 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            ((TextView) value3).setText(getResources().getString(R.string.eck, String.valueOf(i16)));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.az1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oh5.g gVar = this.f103883s;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((RecyclerView) value).setAdapter(this.f103887w);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((RecyclerView) value2).setLayoutManager(new LinearLayoutManager(this));
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SENSITIVE_WORDS_LIMIT_INT, null);
        md2.k4.f304092a.Y2(V6(), null, 20, 10, (48 & 16) != 0 ? true : true, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, null);
        V6().setHint(getResources().getString(R.string.ecm, objM));
        V6().setInputType(1);
        V6().setImeOptions(6);
        V6().setOnEditorActionListener(new jn(this));
        addIconOptionMenu(0, R.raw.icons_outlined_search, new kn(this));
        W6("live_sensitive_word_search", "view_exp", "");
        setMMTitle(getResources().getString(R.string.ecn));
        setBackBtn(new ln(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        kotlinx.coroutines.l.d(us4.m.b(this), null, null, new mn(this, null), 3, null);
        getWindow().getDecorView().post(new on(this));
    }
}
