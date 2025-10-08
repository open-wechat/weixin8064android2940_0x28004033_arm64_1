package qi2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import sf2.j5;
import wq4.ag2;

/* loaded from: classes2.dex */
public final class w0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f337452d;

    public w0(i1 i1Var) {
        this.f337452d = i1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        ag2 ag2Var;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        byte[] byteArray = null;
        m2.j("Finder.FinderPaidCollectionPresenter", "onItemClick: position:" + i16, null);
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 16);
        j5 j5Var = (j5) holder.f20435i;
        boolean z16 = j5Var instanceof a2;
        i1 i1Var = this.f337452d;
        if (z16) {
            a2 a2Var = (a2) j5Var;
            if (a2Var.getFeedObject().getMediaType() != 15) {
                intent.putExtra("key_ref_object_id", a2Var.getFeedObject().getId());
                m mVar = i1Var.f337341f;
                intent.putExtra("key_topic_title", mVar != null ? mVar.k() : null);
                m mVar2 = i1Var.f337341f;
                intent.putExtra("KEY_TOPIC_ID", mVar2 != null ? Long.valueOf(mVar2.m()) : null);
                intent.putExtra("KEY_FROM_PAID_COLLECTION", true);
                m mVar3 = i1Var.f337341f;
                intent.putExtra("paid_collection_username", mVar3 != null ? mVar3.o() : null);
                m mVar4 = i1Var.f337341f;
                if (mVar4 != null && (ag2Var = mVar4.f337394d) != null) {
                    byteArray = ag2Var.toByteArray();
                }
                intent.putExtra("paid_collection_info", byteArray);
                m mVar5 = i1Var.f337341f;
                boolean z17 = mVar5 != null && mVar5.p();
                Activity activity = i1Var.f337336a;
                if (z17) {
                    intent.putExtra("KEY_COLLECTION_PREVIEW_WORDING", activity.getString(R.string.lq_));
                } else {
                    intent.putExtra("KEY_COLLECTION_PREVIEW_WORDING", activity.getString(R.string.f47266mh0));
                }
                fz.e(jz.f126821y1, i1Var.f337336a, intent, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(activity, intent);
                return;
            }
        }
        m mVar6 = i1Var.f337341f;
        String strO = mVar6 != null ? mVar6.o() : null;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (kotlin.jvm.internal.o.b(strO, np2.c.e(context))) {
            return;
        }
        Activity context2 = i1Var.f337336a;
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        u0 u0Var = (u0) zVar.a((AppCompatActivity) context2).e(u0.class);
        if (u0Var != null) {
            u0Var.B3(view, null);
        }
    }
}
