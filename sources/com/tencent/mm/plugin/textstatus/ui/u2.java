package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f164369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f164370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(e3 e3Var, Context context) {
        super(0);
        this.f164369d = e3Var;
        this.f164370e = context;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        e3 e3Var = this.f164369d;
        com.tencent.mm.sdk.platformtools.m2.j(e3Var.f163923e, "onLongClickToPlay", null);
        b64.f fVar = e3Var.A;
        if (fVar != null) {
            f64.o.g(f64.o.f226133a, this.f164370e, 91L, null, fVar, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        }
        return oh5.f0.f319900a;
    }
}
