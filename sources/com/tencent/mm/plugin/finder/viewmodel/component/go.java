package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public final class go extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lo f126474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f126475e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(lo loVar, long j16) {
        super(0);
        this.f126474d = loVar;
        this.f126475e = j16;
    }

    @Override // di5.a
    public Object invoke() throws XmlPullParserException, JSONException, Resources.NotFoundException, IOException {
        lo loVar = this.f126474d;
        Activity context = loVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e = cl2.k.f24702a.h(this.f126475e);
        loVar.F3();
        return oh5.f0.f319900a;
    }
}
