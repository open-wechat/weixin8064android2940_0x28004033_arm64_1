package com.tencent.mm.feature.openmsg.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q0 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        v60.a aVar = new v60.a();
        String stringExtra = getIntent().getStringExtra("key_talker");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.f379221i = stringExtra;
        aVar.f379218f = getIntent().getBooleanExtra("key_is_multi_select", false);
        aVar.f379219g = getIntent().getLongExtra("key_msg_id", 0L);
        long[] longArrayExtra = getIntent().getLongArrayExtra("key_msg_id_list");
        aVar.f379220h = longArrayExtra != null ? ph5.z.t0(longArrayExtra) : new ArrayList();
        String stringExtra2 = getIntent().getStringExtra("key_material_origin");
        aVar.f379217e = stringExtra2 != null ? stringExtra2 : "";
        aVar.f379222m = (MaterialModel) getIntent().getParcelableExtra("key_material_model");
        aVar.f379223n = getIntent().getLongExtra("key_open_type", 2L);
        aVar.f379224o = getIntent().getStringExtra("key_session_id");
        aVar.f379225p = getIntent().getLongExtra("key_scene_type", 0L);
        return aVar;
    }
}
