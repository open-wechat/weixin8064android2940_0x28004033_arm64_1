package u60;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.openmsg.ui.OpenMsgHalfScreenDialog;
import com.tencent.mm.feature.openmsg.ui.OpenMsgUI;
import com.tencent.mm.feature.openmsg.uic.p0;
import d05.j0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f370204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f370206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Long f370207g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370208h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, String str, long j16, Long l16, String str2) {
        super(0);
        this.f370204d = context;
        this.f370205e = str;
        this.f370206f = j16;
        this.f370207g = l16;
        this.f370208h = str2;
    }

    @Override // di5.a
    public Object invoke() {
        j15.c cVar = new j15.c();
        Intent intent = new Intent();
        intent.putExtra("key_open_type", 3L);
        intent.putExtra("key_session_id", this.f370205e);
        intent.putExtra("key_scene_type", this.f370206f);
        intent.putExtra("key_msg_id", this.f370207g);
        intent.putExtra("key_talker", this.f370208h);
        intent.putExtra("key_material_origin", "chat");
        j0.a(intent, com.tencent.mm.feature.openmsg.uic.n.class);
        j0.a(intent, p0.class);
        j0.a(intent, com.tencent.mm.feature.openmsg.uic.d.class);
        cVar.d(intent);
        cVar.f276078a.f276079a = this.f370204d;
        cVar.a(OpenMsgUI.class.getName());
        cVar.b(OpenMsgHalfScreenDialog.class);
        cVar.f();
        return f0.f319900a;
    }
}
