package ek2;

import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import wq4.dz3;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f221905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f221906e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dz3 f221907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Bitmap bitmap, dz3 dz3Var) {
        super(0);
        this.f221905d = hVar;
        this.f221906e = bitmap;
        this.f221907f = dz3Var;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f221905d;
        hVar.f221911d.setImageBitmap(this.f221906e);
        View view = hVar.f221914g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView$setFragment$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView$setFragment$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        hVar.setDimension(r2.getWidth() / r2.getHeight());
        hVar.f221913f.setOnClickListener(new e(hVar, this.f221907f));
        return f0.f319900a;
    }
}
