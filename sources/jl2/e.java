package jl2;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f280874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f280875e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f280876f;

    public e(String str, String str2, Context context) {
        this.f280874d = str;
        this.f280875e = str2;
        this.f280876f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.DebugDialog", "onClick1", null);
        b0.e(this.f280874d + '\n' + this.f280875e);
        co.a.makeText(this.f280876f, "copy done", 0).show();
    }
}
