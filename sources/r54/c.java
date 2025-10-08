package r54;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.lc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f342473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f342474f;

    public c(String str, k kVar, b64.f fVar) {
        this.f342472d = str;
        this.f342473e = kVar;
        this.f342474f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = kotlin.jvm.internal.o.b(this.f342472d, tf1.a.a());
        k kVar = this.f342473e;
        if (zB) {
            s44.m0 m0Var = kVar.V;
            if (m0Var != null) {
                m0Var.a(6, kVar.f342553x);
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            kVar.getClass();
            if (Math.abs(jCurrentTimeMillis - 0) < 500) {
                ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object tag = kVar.b().getTag();
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            m2.j("MicroMsg.TextStatus.BaseMiniStatusLoadLogic", "localIsLike:" + bool, null);
            boolean zB2 = kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ^ true;
            b64.f fVar = kVar.H;
            if (fVar != null && !kotlin.jvm.internal.o.b(tf1.a.a(), kVar.f342539g)) {
                Object tag2 = kVar.b().getTag();
                Boolean bool2 = tag2 instanceof Boolean ? (Boolean) tag2 : null;
                if ((bool2 != null ? bool2.booleanValue() : false) != zB2) {
                    f64.o oVar = f64.o.f226133a;
                    if (zB2) {
                        kVar.t(true);
                        String field_TopicId = fVar.field_TopicId;
                        kotlin.jvm.internal.o.f(field_TopicId, "field_TopicId");
                        String field_StatusID = fVar.field_StatusID;
                        kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
                        rg0.j1.d().g(new t54.j(field_TopicId, field_StatusID, kVar.f342539g, 0, 1));
                        i16 = 0;
                        f64.o.g(oVar, kVar.c(), 13L, "1", fVar, 0L, 0L, 0L, 0L, null, null, 12L, 1008, null);
                    } else {
                        String field_TopicId2 = fVar.field_TopicId;
                        kotlin.jvm.internal.o.f(field_TopicId2, "field_TopicId");
                        String field_StatusID2 = fVar.field_StatusID;
                        kotlin.jvm.internal.o.f(field_StatusID2, "field_StatusID");
                        rg0.j1.d().g(new t54.j(field_TopicId2, field_StatusID2, kVar.f342539g, 1, 1));
                        kVar.t(false);
                        i16 = 0;
                        f64.o.g(oVar, kVar.c(), 12L, null, fVar, 0L, 0L, 0L, 0L, null, null, 12L, 1012, null);
                    }
                    if (zB2) {
                        kVar.b().performHapticFeedback(i16, 3);
                    }
                }
            }
            s44.m0 m0Var2 = kVar.V;
            if (m0Var2 != null) {
                m0Var2.a(2, Boolean.valueOf(zB2));
            }
            b64.f fVar2 = this.f342474f;
            if (zB2) {
                Context contextC = kVar.c();
                d05.z zVar = d05.z.f207384a;
                if (!(contextC instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((lc) zVar.a((AppCompatActivity) contextC).a(lc.class)).B3(fVar2.field_StatusID);
            } else {
                Context contextC2 = kVar.c();
                d05.z zVar2 = d05.z.f207384a;
                if (!(contextC2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((lc) zVar2.a((AppCompatActivity) contextC2).a(lc.class)).C3(fVar2.field_StatusID);
            }
        }
        kVar.f();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$handleLike$likeClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
