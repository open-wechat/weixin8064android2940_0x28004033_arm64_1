package sf2;

import android.content.Context;
import android.text.SpannableString;
import com.tencent.rtmp.TXLiveConstants;
import wq4.io2;

/* loaded from: classes2.dex */
public final class a2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final io2 f355245d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f355246e;

    /* renamed from: f, reason: collision with root package name */
    public final SpannableString f355247f;

    /* renamed from: g, reason: collision with root package name */
    public final int f355248g;

    public a2(io2 divider) {
        kotlin.jvm.internal.o.g(divider, "divider");
        this.f355245d = divider;
        this.f355246e = oh5.h.a(new z1(this));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = divider.getString(1);
        ((w90.e) xVar).getClass();
        this.f355247f = com.tencent.mm.pluginsdk.ui.span.a0.i(context, string);
        this.f355248g = divider.getInteger(2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof a2)) {
            return -1;
        }
        io2 io2Var = ((a2) obj).f355245d;
        long j16 = io2Var.getLong(3);
        io2 io2Var2 = this.f355245d;
        return (j16 == io2Var2.getLong(3) && io2Var.getInteger(2) == io2Var2.getInteger(2) && kotlin.jvm.internal.o.b(io2Var.getString(1), io2Var2.getString(1))) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return ((Number) ((oh5.n) this.f355246e).getValue()).longValue();
    }

    @Override // c75.c
    public int h() {
        return TXLiveConstants.PLAY_EVT_CHANGE_ROTATION;
    }

    public String toString() {
        return "ItemId=" + getItemId() + ",ItemType=2011 tipStyle=" + this.f355248g + " tip=" + ((Object) this.f355247f);
    }
}
