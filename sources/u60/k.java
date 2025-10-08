package u60;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.openmsg.ui.OpenMsgHalfScreenDialog;
import com.tencent.mm.feature.openmsg.ui.OpenMsgUI;
import com.tencent.mm.feature.openmsg.uic.o0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import d05.j0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f370197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f370198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f370200g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370201h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f370202i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f370203m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, long j16, String str, long j17, String str2, String str3, String str4) {
        super(0);
        this.f370197d = context;
        this.f370198e = j16;
        this.f370199f = str;
        this.f370200g = j17;
        this.f370201h = str2;
        this.f370202i = str3;
        this.f370203m = str4;
    }

    @Override // di5.a
    public Object invoke() {
        j15.c cVar = new j15.c();
        Intent intent = new Intent();
        intent.putExtra("key_open_type", this.f370198e);
        intent.putExtra("key_session_id", this.f370199f);
        intent.putExtra("key_scene_type", this.f370200g);
        intent.putExtra("key_is_multi_select", false);
        intent.putExtra("key_material_model", new MaterialModel(this.f370201h, this.f370202i, this.f370203m));
        intent.putExtra("key_material_origin", "");
        j0.a(intent, com.tencent.mm.feature.openmsg.uic.h.class);
        j0.a(intent, o0.class);
        cVar.d(intent);
        cVar.f276078a.f276079a = this.f370197d;
        cVar.a(OpenMsgUI.class.getName());
        cVar.b(OpenMsgHalfScreenDialog.class);
        cVar.f();
        return f0.f319900a;
    }
}
