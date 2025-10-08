package com.tencent.mm.plugin.gallery.ui.uic;

import ah0.v;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.jvm.internal.o;
import rt2.c;
import rt2.i;

/* loaded from: classes10.dex */
public final class AlbumEventUIC extends c {

    /* renamed from: f, reason: collision with root package name */
    public final AlbumEventUIC$livePhotoUseStateEventListener$1 f130237f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.gallery.ui.uic.AlbumEventUIC$livePhotoUseStateEventListener$1] */
    public AlbumEventUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f130237f = new IListener<LivePhotoUseStateEvent>(activity, this) { // from class: com.tencent.mm.plugin.gallery.ui.uic.AlbumEventUIC$livePhotoUseStateEventListener$1

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AlbumEventUIC f130238d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                this.f130238d = this;
                o.e(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                this.__eventId = -826057574;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LivePhotoUseStateEvent event = (LivePhotoUseStateEvent) iEvent;
                o.g(event, "event");
                v.V(new i(event, this.f130238d));
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
    }
}
