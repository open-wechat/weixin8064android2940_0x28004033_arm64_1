package com.tencent.mm.ui.media.base.image;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import b53.a;
import b53.h;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import k43.k;
import kotlin.jvm.internal.o;
import rd5.t0;
import x15.g;

/* loaded from: classes3.dex */
public final class BaseTranslationDataComponent extends k implements a {

    /* renamed from: d */
    public h f195985d;

    /* renamed from: e */
    public int f195986e;

    /* renamed from: f */
    public String f195987f;

    /* renamed from: g */
    public final Map f195988g;

    /* renamed from: h */
    public final IListener f195989h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTranslationDataComponent(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        Object filePath = (7 & 1) != 0 ? "" : null;
        Object fileId = (7 & 2) != 0 ? "" : null;
        String aesKey = (7 & 4) != 0 ? "" : null;
        o.g(filePath, "filePath");
        o.g(fileId, "fileId");
        o.g(aesKey, "aesKey");
        this.f195987f = "";
        this.f195988g = new HashMap();
        final b0 b0Var = b0.f50648d;
        this.f195989h = new IListener<ScanTranslationResultEvent>(b0Var) { // from class: com.tencent.mm.ui.media.base.image.BaseTranslationDataComponent$resultEventListener$1
            {
                this.__eventId = -1699517927;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanTranslationResultEvent event = (ScanTranslationResultEvent) iEvent;
                o.g(event, "event");
                m2.j("MediaGallery.DefaultTranslateDataComponent", "scanTranslationResult " + event.f52085g.f212513a + ", " + event.f52085g.f212515c, null);
                ((t0) t0.f344539d).B(new g(this.f195990d, event));
                return true;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f195989h.dead();
        ((HashMap) this.f195988g).clear();
    }

    @Override // k43.l, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        this.f195989h.alive();
    }
}
