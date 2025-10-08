package w02;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import rn0.g1;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.al0;
import wq4.jl0;
import wq4.kl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class x0 extends c {
    public static boolean l(Context context, jl0 jl0Var, zk0 zk0Var, boolean z16) {
        m2.j("MicroMsg.FavVideoListItem", "handleMpVideoItem %s/%s", jl0Var.f402510n, jl0Var.f402509m);
        g1 g1Var = new g1();
        g1Var.f399823p = jl0Var.f402510n;
        g1Var.f399824q = jl0Var.f402511o;
        g1Var.f399814d = jl0Var.f402515s;
        g1Var.f399815e = jl0Var.f402516t;
        g1Var.f399816f = jl0Var.f402509m;
        g1Var.f399817g = zk0Var.f416077d;
        g1Var.f399818h = jl0Var.f402514r;
        g1Var.f399820m = jl0Var.f402505f;
        g1Var.f399821n = jl0Var.f402506g;
        g1Var.f399819i = jl0Var.f402508i;
        g1Var.f399822o = zk0Var.A;
        m2.j("MicroMsg.FavVideoListItem", "[ImageGalleryUI] showImgGallery", null);
        Intent intent = new Intent();
        intent.putExtra("show_search_chat_content_result", false);
        intent.putExtra("img_gallery_msg_id", 0);
        intent.putExtra("img_gallery_talker", jl0Var.f402510n);
        intent.putExtra("img_gallery_chatroom_name", false);
        kl0 kl0Var = jl0Var.f402513q;
        if (kl0Var != null) {
            intent.putExtra("img_gallery_width", kl0Var.f403221f).putExtra("img_gallery_height", jl0Var.f402513q.f403222g).putExtra("img_gallery_left", jl0Var.f402513q.f403219d).putExtra("img_gallery_top", jl0Var.f402513q.f403220e);
        }
        intent.putExtra("img_gallery_is_mp_video_without_msg", true);
        intent.putExtra("img_gallery_mp_video_click_from", 0);
        intent.putExtra("img_gallery_path", zk0Var.T);
        intent.putExtra("show_enter_grid", false);
        intent.putExtra("KOpenArticleSceneFromScene", 24);
        intent.putExtra("img_preview_only", z16);
        try {
            intent.putExtra("img_gallery_mp_share_video_info", g1Var.toByteArray());
        } catch (IOException e16) {
            m2.e("MicroMsg.FavVideoListItem", "handleMpVideoItem toByteArray ex %s", e16.getMessage());
        }
        oq4.l.u(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", intent, null);
        ((Activity) context).overridePendingTransition(0, 0);
        return true;
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View viewInflate;
        w0 w0Var;
        b(viewGroup);
        Context context = viewGroup.getContext();
        if (view == null) {
            w0Var = new w0();
            viewInflate = View.inflate(context, R.layout.abj, null);
            a(viewInflate, w0Var, d2Var);
            w0Var.f388235k = (ImageView) viewInflate.findViewById(R.id.duu);
            w0Var.f388236l = (TextView) viewInflate.findViewById(R.id.dx7);
        } else {
            viewInflate = view;
            w0Var = (w0) view.getTag();
        }
        w0Var.f388236l.setVisibility(0);
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList.size() <= 0 || ((zk0) linkedList.getFirst()).f416120y <= 0) {
            w0Var.f388236l.setText("");
        } else {
            w0Var.f388236l.setText(p6.b(context, ((zk0) linkedList.getFirst()).f416120y));
        }
        f(w0Var, d2Var);
        c.j(w0Var.f388235k, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        k(w0Var.f388235k);
        fa faVar = this.f388128c;
        ImageView imageView = w0Var.f388235k;
        int i16 = this.f388126a;
        faVar.c(imageView, zk0VarG, d2Var, R.raw.app_attach_file_icon_video, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        al0 al0Var;
        w0 w0Var = (w0) view.getTag();
        Context context = view.getContext();
        zk0 zk0VarG = o1.G(w0Var.f388165a);
        View viewFindViewById = view.findViewById(R.id.duu);
        if (zk0VarG != null && (al0Var = zk0VarG.A1) != null && al0Var.f394877x != null) {
            int[] iArr = new int[2];
            if (viewFindViewById != null) {
                int width = viewFindViewById.getWidth();
                int height = viewFindViewById.getHeight();
                viewFindViewById.getLocationInWindow(iArr);
                jl0 jl0Var = zk0VarG.A1.f394877x;
                kl0 kl0Var = new kl0();
                jl0Var.f402513q = kl0Var;
                kl0Var.f403219d = iArr[0];
                kl0Var.f403220e = iArr[1];
                kl0Var.f403221f = width;
                kl0Var.f403222g = height;
            }
        }
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, w0Var.f388165a, vl0Var);
    }
}
