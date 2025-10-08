package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import gl.b8;
import java.util.UUID;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\t\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabSearchFragment;", "Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment;", "", "getFeedFrom", "getType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvTabSearchFragment extends MusicMvTabFragment {

    /* renamed from: w */
    public int f142919w;

    /* renamed from: x */
    public com.tencent.mm.protobuf.g f142920x;

    /* renamed from: y */
    public String f142921y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvTabSearchFragment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public void c(b8 b8Var, String str) {
        this.music = b8Var;
        this.keyword = str;
        if (this.f142921y == null) {
            this.f142921y = UUID.randomUUID().toString();
        }
        String str2 = this.f142921y;
        if (str2 == null || str == null) {
            return;
        }
        String str3 = str.length() > 0 ? str : null;
        if (str3 != null) {
            al2 al2Var = new al2();
            al2Var.set(5, 93);
            ah0.v.S(new zo.p0(str3, this.f142919w, str2, this.f142920x, 12, al2Var, null, null, null, null, false, 0, 4032, null).j(), new w3(this));
            MvCreateActionStruct mvCreateActionStructC = xa3.g0.f421913a.c();
            mvCreateActionStructC.f56584t = mvCreateActionStructC.b("KeyWord", str3, true);
            mvCreateActionStructC.f56585u = mvCreateActionStructC.b("ExpId", "", true);
            mvCreateActionStructC.f56575k = 3L;
            mvCreateActionStructC.k();
            mvCreateActionStructC.o();
        }
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getFeedFrom() {
        return 7;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getType() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvTabSearchFragment(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        kotlin.jvm.internal.o.g(context, "context");
        rg0.j1.d().a(3820, this);
    }
}
