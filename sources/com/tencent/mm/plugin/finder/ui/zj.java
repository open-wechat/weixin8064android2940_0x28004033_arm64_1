package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class zj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ck f122326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(ck ckVar) {
        super(1);
        this.f122326d = ckVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MaasAlbumTemplateHelper", "get maas permission", null);
        ck ckVar = this.f122326d;
        ck.a(ckVar, false);
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).da(true);
        FinderAlbumUI finderAlbumUI = ckVar.f121323a;
        finderAlbumUI.getClass();
        ArrayList arrayList = new ArrayList(finderAlbumUI.f130129m.f339701g);
        if (!arrayList.isEmpty()) {
            gi3.e.f247261c.f247262a = finderAlbumUI;
            finderAlbumUI.H7(arrayList);
        }
        return oh5.f0.f319900a;
    }
}
