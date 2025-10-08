package u32;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f369346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f369347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f369348f;

    public h0(String str, FinderJumpInfo finderJumpInfo, di5.l lVar) {
        this.f369346d = str;
        this.f369347e = finderJumpInfo;
        this.f369348f = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert$setFollowPatBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "onItemClick click comment ref " + this.f369346d + ", jumpInfo=" + j42.b0.d(this.f369347e), null);
        kotlin.jvm.internal.o.d(view);
        this.f369348f.invoke(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert$setFollowPatBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
