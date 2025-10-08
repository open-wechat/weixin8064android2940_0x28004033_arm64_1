package l32;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import sf2.j5;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class y implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ i0 f295614d;

    public y(i0 i0Var) {
        this.f295614d = i0Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        String string;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        a2 a2Var = (a2) holder.f20435i;
        m2.j("Finder.FinderCollectionPresenter", "onItemClick: position:" + i16 + ", item:" + a2Var.getItemId(), null);
        Intent intent = new Intent();
        i0 i0Var = this.f295614d;
        ss0 ss0Var = i0Var.f295559f;
        int integer = ss0Var != null ? ss0Var.getInteger(21) : 0;
        if (integer <= 0) {
            integer = 16;
        }
        j5 j5Var = (j5) holder.f20435i;
        if (j5Var instanceof a2) {
            a2 a2Var2 = (a2) j5Var;
            if (a2Var2.getFeedObject().getMediaType() != 15) {
                intent.putExtra("key_ref_object_id", a2Var2.getFeedObject().getId());
                intent.putExtra("key_topic_type", integer);
                ss0 ss0Var2 = i0Var.f295559f;
                if (ss0Var2 == null || (string = ss0Var2.getString(1)) == null) {
                    string = "";
                }
                intent.putExtra("key_topic_title", string);
                ss0 ss0Var3 = i0Var.f295559f;
                intent.putExtra("KEY_TOPIC_ID", ss0Var3 != null ? ss0Var3.getLong(0) : 0L);
                intent.putExtra("KEY_CLICK_FEED_ID", a2Var.getItemId());
                intent.putExtra("KEY_CLICK_FEED_POSITION", i16);
                ss0 ss0Var4 = i0Var.f295559f;
                intent.putExtra("KEY_COLLECTION_INFO", ss0Var4 != null ? ss0Var4.toByteArray() : null);
                fz.e(jz.f126821y1, i0Var.f295554a, intent, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(i0Var.f295554a, intent);
            }
        }
    }
}
