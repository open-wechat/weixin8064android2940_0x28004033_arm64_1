package com.tencent.mm.plugin.magicbrush.core.event;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static p f139177a;

    /* renamed from: b, reason: collision with root package name */
    public static final IListener f139178b;

    static {
        final b0 b0Var = b0.f50648d;
        f139178b = new IListener<CheckLanguageChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.magicbrush.core.event.MagicBrushMainProcessEvent$checkLanguageChangeListener$1
            {
                this.__eventId = -1187832230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckLanguageChangeEvent event = (CheckLanguageChangeEvent) iEvent;
                o.g(event, "event");
                String strF = k2.f(a3.f181960a);
                m2.j("MagicBrushMainProcessEvent", "checkLanguageChangeIListener language:%s", strF);
                p pVar = a.f139177a;
                if (pVar == null) {
                    return true;
                }
                lf0.g gVar = new lf0.g();
                gVar.h(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, strF);
                String string = gVar.toString();
                o.f(string, "toString(...)");
                pVar.invoke("onLanguageChange", string);
                return true;
            }
        };
    }
}
