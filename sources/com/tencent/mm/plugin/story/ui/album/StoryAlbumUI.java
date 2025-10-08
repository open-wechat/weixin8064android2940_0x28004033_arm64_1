package com.tencent.mm.plugin.story.ui.album;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c24.g;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import gl.d4;
import h24.f;
import h24.m;
import h24.n;
import h24.p;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import t14.a;
import t14.b;
import v14.v;
import v14.w;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/album/StoryAlbumUI;", "Lcom/tencent/mm/ui/MMFragment;", "Lt14/b;", "<init>", "()V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryAlbumUI extends MMFragment implements b {

    /* renamed from: m */
    public static final /* synthetic */ int f161979m = 0;

    /* renamed from: d */
    public RecyclerView f161980d;

    /* renamed from: e */
    public TextView f161981e;

    /* renamed from: f */
    public View f161982f;

    /* renamed from: g */
    public f f161983g;

    /* renamed from: h */
    public a f161984h;

    /* renamed from: i */
    public String f161985i = "";

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View v16) {
        Intent intent;
        o.g(v16, "v");
        super.dealContentView(v16);
        this.f161984h = new g(this);
        FragmentActivity activity = getActivity();
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra(d4.COL_USERNAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f161985i = stringExtra;
        m2.j("MicroMsg.StoryAlbumUI", "initViews username=" + this.f161985i, null);
        View viewFindViewById = v16.findViewById(R.id.rk);
        o.f(viewFindViewById, "findViewById(...)");
        this.f161980d = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = v16.findViewById(R.id.rn);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = v16.findViewById(R.id.ol);
        o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = v16.findViewById(R.id.ro);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = v16.findViewById(R.id.om);
        o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = v16.findViewById(R.id.rj);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f161981e = (TextView) viewFindViewById6;
        View viewFindViewById7 = v16.findViewById(R.id.ri);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f161982f = viewFindViewById7;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/album/StoryAlbumUI", "initViews", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/story/ui/album/StoryAlbumUI", "initViews", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f fVar = new f();
        this.f161983g = fVar;
        fVar.f258549o = new n(this);
        fVar.f258550p = h24.o.f258562d;
        RecyclerView recyclerView = this.f161980d;
        if (recyclerView == null) {
            o.o("mRecyclerView");
            throw null;
        }
        recyclerView.setAdapter(fVar);
        RecyclerView recyclerView2 = this.f161980d;
        if (recyclerView2 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView3 = this.f161980d;
        if (recyclerView3 == null) {
            o.o("mRecyclerView");
            throw null;
        }
        recyclerView3.f(new p(this));
        a aVar = this.f161984h;
        if (aVar == null) {
            o.o("mPresenter");
            throw null;
        }
        String userName = this.f161985i;
        g gVar = (g) aVar;
        o.g(userName, "userName");
        gVar.f19148e = userName;
        gVar.a(gVar.f19151h);
        j1.n().f345592b.a(191, gVar);
        j1.n().f345592b.a(3926, gVar);
        j1.n().f345592b.a(764, gVar);
        a aVar2 = this.f161984h;
        if (aVar2 == null) {
            o.o("mPresenter");
            throw null;
        }
        v vVar = w.f377876t;
        vVar.l().post(new c24.b((g) aVar2));
        a aVar3 = this.f161984h;
        if (aVar3 != null) {
            vVar.l().post(new c24.c((g) aVar3));
        } else {
            o.o("mPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.cw5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            a aVar = this.f161984h;
            if (aVar != null) {
                w.f377876t.l().post(new c24.b((g) aVar));
            } else {
                o.o("mPresenter");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.hg);
        setBackBtn(new m(this));
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f161984h;
        if (aVar == null) {
            o.o("mPresenter");
            throw null;
        }
        g gVar = (g) aVar;
        j1.n().f345592b.s(191, gVar);
        j1.n().f345592b.s(3926, gVar);
        j1.n().f345592b.s(764, gVar);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
