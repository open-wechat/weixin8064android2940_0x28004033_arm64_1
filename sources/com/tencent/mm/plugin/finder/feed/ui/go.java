package com.tencent.mm.plugin.finder.feed.ui;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public final class go implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectLocalFileRouterUI f104344d;

    public go(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        this.f104344d = selectLocalFileRouterUI;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        StringBuilder sb6 = new StringBuilder("mediaId:");
        sb6.append(str);
        sb6.append(" startRet:");
        sb6.append(i16);
        sb6.append(" sceneResult:");
        sb6.append(gVar);
        sb6.append(" finishedLength:");
        sb6.append(fVar != null ? Long.valueOf(fVar.field_finishedLength) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", sb6.toString(), null);
        int i17 = gVar != null ? gVar.field_retCode : 0;
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104344d;
        if ((i16 != 0 && i16 != -21005) || i17 != 0) {
            ah0.v.V(new eo(i16, i17, selectLocalFileRouterUI));
            int i18 = SelectLocalFileRouterUI.f103903q;
            selectLocalFileRouterUI.getClass();
            ah0.v.J(null, new ko(selectLocalFileRouterUI));
            return 0;
        }
        if (kotlin.jvm.internal.o.b(selectLocalFileRouterUI.f103911o, str) && gVar != null) {
            String str2 = gVar.field_fileUrl;
            if (str2 == null) {
                str2 = "";
            }
            ah0.v.V(new fo(str2, selectLocalFileRouterUI));
            ah0.v.J(null, new ko(selectLocalFileRouterUI));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
