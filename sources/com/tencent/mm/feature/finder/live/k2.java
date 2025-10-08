package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.cr1;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class k2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f62934a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v4 f62935b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f62936c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jp1 f62937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f62938e;

    public k2(FinderObject finderObject, v4 v4Var, Context context, jp1 jp1Var, di5.l lVar) {
        this.f62934a = finderObject;
        this.f62935b = v4Var;
        this.f62936c = context;
        this.f62937d = jp1Var;
        this.f62938e = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        String description;
        String string;
        jp1 liveInfo;
        cr1 cr1Var;
        FinderObject finderObject = this.f62934a;
        Intent intentPutExtra = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || (cr1Var = (cr1) liveInfo.getCustom(25)) == null) ? null : new Intent().putExtra("KEY_PARAMS_LAYER_SHOW_INFO", cr1Var.toByteArray());
        jp1 liveInfo2 = finderObject.getLiveInfo();
        if (liveInfo2 != null) {
            int integer = liveInfo2.getInteger(12);
            if (intentPutExtra != null) {
                intentPutExtra.putExtra("KEY_PARAMS_SOURCE_TYPE", integer);
            }
        }
        jp1 liveInfo3 = finderObject.getLiveInfo();
        if (liveInfo3 != null && (string = liveInfo3.getString(22)) != null && intentPutExtra != null) {
            intentPutExtra.putExtra("KEY_PARAMS_GAME_APP_ID", string);
        }
        v4 v4Var = this.f62935b;
        Context context = this.f62936c;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        Context context2 = context;
        long id6 = finderObject.getId();
        Long lValueOf = Long.valueOf(this.f62937d.getLong(0));
        String objectNonceId = finderObject.getObjectNonceId();
        String str2 = "";
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null && (description = objectDesc.getDescription()) != null) {
            str2 = description;
        }
        v4Var.Ta(intentPutExtra, context2, id6, lValueOf, objectNonceId, k4Var.d(str2), "", finderObject.getSessionBuffer(), "");
        di5.l lVar = this.f62938e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }
}
