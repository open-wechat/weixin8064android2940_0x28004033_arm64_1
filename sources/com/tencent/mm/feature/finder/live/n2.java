package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f62972d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62973e;

    /* renamed from: f, reason: collision with root package name */
    public int f62974f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62975g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f62976h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v4 f62977i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f62978m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f62979n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ImageView f62980o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(long j16, v4 v4Var, Context context, String str, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f62976h = j16;
        this.f62977i = v4Var;
        this.f62978m = context;
        this.f62979n = str;
        this.f62980o = imageView;
    }

    public static final void a(ImageView imageView, int i16) {
        int i17 = dc5.i.f210112a;
        int i18 = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? 0 : R.drawable.bqk : R.drawable.bqj : R.drawable.bqi : R.drawable.bqh : R.drawable.bqg;
        if (i18 == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(i18);
            imageView.setVisibility(0);
        }
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n2 n2Var = new n2(this.f62976h, this.f62977i, this.f62978m, this.f62979n, this.f62980o, continuation);
        n2Var.f62975g = obj;
        return n2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x017b -> B:32:0x0181). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.n2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
