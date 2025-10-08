package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class p4 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f98533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f98534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f98535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98536g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f98537h;

    public p4(boolean z16, FinderJumpInfo finderJumpInfo, w5 w5Var, c75.s0 s0Var, sf2.z0 z0Var) {
        this.f98533d = z16;
        this.f98534e = finderJumpInfo;
        this.f98535f = w5Var;
        this.f98536g = s0Var;
        this.f98537h = z0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws JSONException {
        String necessary_params;
        NativeInfo native_info;
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "feedId:" + ah0.v.t(req.getLong(0)) + ", scene:" + req.getInteger(1) + ", optype:" + req.getInteger(2), null);
        if (ret.getInteger(1) == 0) {
            int i16 = !this.f98533d ? 1 : 0;
            FinderJumpInfo finderJumpInfo = this.f98534e;
            if (finderJumpInfo == null || (native_info = finderJumpInfo.getNative_info()) == null || (necessary_params = native_info.getNecessary_params()) == null) {
                necessary_params = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderExt", "[updateOpParams] hideFlag:" + i16 + ", necessaryParams:" + necessary_params, null);
            try {
                JSONObject jSONObject = new JSONObject(necessary_params);
                jSONObject.put("hide_flag", i16);
                NativeInfo native_info2 = finderJumpInfo != null ? finderJumpInfo.getNative_info() : null;
                if (native_info2 != null) {
                    native_info2.setNecessary_params(jSONObject.toString());
                }
            } catch (JSONException unused) {
            }
            this.f98535f.w(this.f98536g, this.f98537h.E, true);
        }
    }
}
