package com.tencent.mm.plugin.gallery.ui.uic;

import ah0.v;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import rt2.d;
import rt2.g1;

/* loaded from: classes10.dex */
public final class ImagePreviewEventUIC extends d {

    /* renamed from: d, reason: collision with root package name */
    public final ImagePreviewEventUIC$livePhotoUseStateEventListener$1 f130239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.gallery.ui.uic.ImagePreviewEventUIC$livePhotoUseStateEventListener$1] */
    public ImagePreviewEventUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f130239d = new IListener<LivePhotoUseStateEvent>(activity, this) { // from class: com.tencent.mm.plugin.gallery.ui.uic.ImagePreviewEventUIC$livePhotoUseStateEventListener$1

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ImagePreviewEventUIC f130240d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                this.f130240d = this;
                o.e(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                this.__eventId = -826057574;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LivePhotoUseStateEvent event = (LivePhotoUseStateEvent) iEvent;
                o.g(event, "event");
                v.V(new g1(event, this.f130240d));
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.ImagePreviewEventUIC", "onCreate", null);
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.ImagePreviewEventUIC", "onDestroy", null);
        dead();
    }
}
