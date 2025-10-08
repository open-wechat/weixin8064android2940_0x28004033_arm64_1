package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes9.dex */
public final class oc implements sf2.k5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pc f121885a;

    public oc(pc pcVar) {
        this.f121885a = pcVar;
    }

    @Override // sf2.k5
    public void a(String coverUrl, int i16, int i17, String str) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        pc pcVar = this.f121885a;
        qp2.f fVar = pcVar.f121920b;
        if (fVar != null) {
            fVar.b();
        }
        if (i17 != 0) {
            if (i17 != -5000 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = pcVar.b(R.string.f9c);
            } else {
                kotlin.jvm.internal.o.d(str);
            }
            tw4.u7.g(pcVar.f121919a, str);
        } else {
            ah0.v.V(nc.f121854d);
        }
        pcVar.getClass();
        FinderFeedUiActionEvent finderFeedUiActionEvent = new FinderFeedUiActionEvent();
        dl.hb hbVar = finderFeedUiActionEvent.f51623g;
        hbVar.f213017b = CodecError.QUEUEINPUTBUFFER_CODEC_EXCEPTION;
        hbVar.f213021f = "";
        hbVar.f213020e = 0;
        finderFeedUiActionEvent.e();
    }
}
