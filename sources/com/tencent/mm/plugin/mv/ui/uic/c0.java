package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import wq4.j05;
import wq4.zl5;

/* loaded from: classes4.dex */
public final class c0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f142251d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f142252e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f142253f;

    /* renamed from: g, reason: collision with root package name */
    public MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList f142254g;

    /* renamed from: h, reason: collision with root package name */
    public pb3.t0 f142255h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142251d = oh5.h.a(new b0(activity));
        this.f142252e = oh5.h.a(new t(activity));
        this.f142253f = oh5.h.a(new s(activity));
    }

    public static final WxRecyclerView B3(c0 c0Var) {
        return (WxRecyclerView) ((oh5.n) c0Var.f142251d).getValue();
    }

    public final Button C3() {
        return (Button) ((oh5.n) this.f142252e).getValue();
    }

    public final void D3(int i16) {
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList = this.f142254g;
        if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList != null) {
            Intent intent = new Intent();
            j05 j05Var = new j05();
            for (ab3.j jVar : musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList.f143239o) {
                LinkedList linkedList = j05Var.f402011e;
                zl5 zl5Var = new zl5();
                zl5Var.f416172e = jVar.f2164g;
                zl5Var.f416171d = jVar.f2163f;
                linkedList.add(zl5Var);
            }
            intent.putExtra("PreviewItemObjCallbackAction", i16);
            intent.putExtra("PreviewItemObjCallback", j05Var.toByteArray());
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        b bVar = (b) c1VarA;
        bVar.B3().o0(getActivity(), new w(this, bVar));
        bVar.B3().o0(getActivity(), new z(this));
        C3().setOnClickListener(new a0(this));
    }
}
