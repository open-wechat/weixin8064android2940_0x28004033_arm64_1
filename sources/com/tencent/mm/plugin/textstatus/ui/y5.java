package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusCustomIconRecommendReqDebugToast;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import gf5.na0;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class y5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f164456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f164457e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164458f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(MMEditText mMEditText, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, Continuation continuation) {
        super(2, continuation);
        this.f164457e = mMEditText;
        this.f164458f = textStatusDoWhatActivityV2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y5 y5Var = new y5(this.f164457e, this.f164458f, continuation);
        y5Var.f164456d = obj;
        return y5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        y5 y5Var = (y5) create((na0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        na0 na0Var = (na0) this.f164456d;
        Context context = this.f164457e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        k64.d dVar = (k64.d) zVar.a((AppCompatActivity) context).a(k64.d.class);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164458f;
        com.tencent.mm.plugin.appbrand.service.n4 n4Var = textStatusDoWhatActivityV2.f163624y;
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        String str = dVar.f286620d;
        if (na0Var == null || n4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onCollectRecommendIconResp: null", null);
        } else if (mMEditText == null || kotlin.jvm.internal.o.b(mMEditText.getText().toString(), na0Var.getText())) {
            LinkedList linkedList = na0Var.f242713d;
            kotlin.jvm.internal.o.f(linkedList, "getRecommendIconIds(...)");
            if (!linkedList.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("recommend_icons", new JSONArray((Collection) linkedList));
                jSONObject.put(MimeTypes.BASE_TYPE_TEXT, na0Var.getText());
                com.tencent.mm.sdk.platformtools.m2.j(str, "onCollectRecommendIconResp: icon size=" + linkedList.size() + ", wording=" + na0Var.getText(), null);
                ((com.tencent.mm.plugin.appbrand.s8) n4Var).u("onRequestRecommendIconComplete", jSONObject);
                Activity context2 = dVar.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                n64.e eVar = (n64.e) zVar2.a((AppCompatActivity) context2).a(n64.e.class);
                eVar.getClass();
                eVar.f309177i = linkedList;
                if ((vs4.c.a() || com.tencent.mm.sdk.platformtools.v9.f182561c) && 1 == v55.c1.f378898a.g(new RepairerConfigTextStatusCustomIconRecommendReqDebugToast())) {
                    Toast.makeText(dVar.getContext(), "Debug:RecommendIconCount=" + linkedList.size(), 0).show();
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onCollectRecommendIconResp: skip", null);
        }
        return oh5.f0.f319900a;
    }
}
