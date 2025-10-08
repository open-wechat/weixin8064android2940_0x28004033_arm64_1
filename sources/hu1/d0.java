package hu1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;

/* loaded from: classes10.dex */
public final class d0 implements lq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f265202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f265203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f265204c;

    public d0(c4 c4Var, Context context, h0 h0Var) {
        this.f265202a = c4Var;
        this.f265203b = context;
        this.f265204c = h0Var;
    }

    @Override // lq.o
    public void a(boolean z16) {
        ThreadManager.runOnUiThread(new c0(this.f265202a, z16, this.f265203b, this.f265204c));
    }
}
