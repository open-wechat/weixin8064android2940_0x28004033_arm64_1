package com.tencent.mm.plugin.emoji.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes10.dex */
public class EmojiSortFragment extends MMFragment implements ht4.o0, com.tencent.mm.modelbase.u0 {

    /* renamed from: q */
    public static final /* synthetic */ int f92430q = 0;

    /* renamed from: d */
    public ot1.k f92431d;

    /* renamed from: e */
    public DragSortListView f92432e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.emoji.model.p0 f92433f;

    /* renamed from: g */
    public du1.z f92434g;

    /* renamed from: h */
    public Vibrator f92435h;

    /* renamed from: i */
    public int f92436i;

    /* renamed from: m */
    public ProgressDialog f92437m;

    /* renamed from: n */
    public final q55.o f92438n;

    /* renamed from: o */
    public final q55.i f92439o;

    /* renamed from: p */
    public final q55.s f92440p;

    public EmojiSortFragment(com.tencent.mm.plugin.emoji.model.p0 p0Var) {
        super(true);
        this.f92438n = new v2(this);
        this.f92439o = new w2(this);
        this.f92440p = new x2(this);
        this.f92433f = p0Var;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.a7f;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this);
        rg0.j1.n().f345592b.a(717, this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
        rg0.j1.n().f345592b.s(717, this);
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ot1.k kVar;
        if (str == null || !str.equals("event_update_group") || (kVar = this.f92431d) == null) {
            return;
        }
        kVar.f322279f.reset();
        kVar.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var != this.f92434g) {
            return;
        }
        ProgressDialog progressDialog = this.f92437m;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.s(getContext(), getString(R.string.by9), "", new y2(this));
            return;
        }
        this.f92433f.c();
        if (getActivity() != null) {
            Intent intent = new Intent();
            intent.putExtra("sortRet", 0);
            getActivity().setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setBackBtn(new s2(this));
        setMMTitle(getString(R.string.iql));
        addTextOptionMenu(0, getString(R.string.v5), new t2(this));
        ((TextView) findViewById(R.id.ddw)).setText(R.string.byy);
        this.f92435h = (Vibrator) getContext().getSystemService("vibrator");
        DragSortListView dragSortListView = (DragSortListView) findViewById(android.R.id.list);
        this.f92432e = dragSortListView;
        dragSortListView.setDropListener(this.f92438n);
        this.f92432e.setRemoveListener(this.f92440p);
        this.f92432e.setDragListener(this.f92439o);
        ot1.k kVar = new ot1.k(getContext(), this.f92433f);
        this.f92431d = kVar;
        this.f92432e.setAdapter((ListAdapter) kVar);
    }
}
