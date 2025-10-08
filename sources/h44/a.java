package h44;

import android.content.Context;
import android.text.SpannableString;
import android.widget.ImageView;
import bv4.n0;
import c44.k;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fj0.d;
import g44.b;
import g44.f;
import g44.j;
import gj0.c;
import java.util.ArrayList;
import java.util.LinkedList;
import kj0.g;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import w90.e;
import wq4.f94;
import x90.x;

/* loaded from: classes9.dex */
public final class a extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f callback) {
        super(callback);
        o.g(callback, "callback");
    }

    @Override // g44.j
    public int a(MultiTaskInfo data) {
        o.g(data, "data");
        return R.drawable.cg1;
    }

    @Override // g44.j
    public String b(MultiTaskInfo multiTaskInfo) {
        String strR = is4.a.r(a3.f181960a, R.string.rs);
        o.f(strR, "getString(...)");
        return strR;
    }

    @Override // g44.j
    public void d(int i16, b viewHolder, k viewModel) {
        LinkedList<FinderMedia> media;
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        super.d(i16, viewHolder, viewModel);
        f94 f94Var = new f94();
        try {
            f94Var.parseFrom(((MultiTaskInfo) ((ArrayList) viewModel.f19559d).get(i16)).field_data);
        } catch (Throwable th6) {
            m2.e("TaskBarSectionOtherViewVideoHelper", "MegaVideoFloatBallInfo parse fail", th6);
        }
        if (f94Var.getList(6).isEmpty()) {
            return;
        }
        Context context = viewHolder.itemView.getContext();
        FinderObject finderObject = (FinderObject) f94Var.getList(6).get(0);
        FinderContact contact = finderObject.getContact();
        CharSequence nickname = contact != null ? contact.getNickname() : null;
        if (nickname == null) {
            nickname = new SpannableString("");
        }
        if (nickname.length() > 0) {
            x xVar = (x) n0.c(x.class);
            String str = ((Object) nickname) + is4.a.r(context, R.string.rt);
            ((e) xVar).getClass();
            nickname = a0.i(context, str);
        }
        viewHolder.f236046f.setText(nickname);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        FinderMedia finderMedia = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : (FinderMedia) ph5.n0.X(media);
        String coverUrl = finderMedia != null ? finderMedia.getCoverUrl() : null;
        boolean z16 = x8.f182599a;
        if (coverUrl == null) {
            coverUrl = "";
        }
        String cover_url_token = finderMedia != null ? finderMedia.getCover_url_token() : null;
        if (cover_url_token == null) {
            cover_url_token = "";
        }
        String strConcat = coverUrl.concat(cover_url_token);
        String thumbUrl = finderMedia != null ? finderMedia.getThumbUrl() : null;
        if (thumbUrl == null) {
            thumbUrl = "";
        }
        String thumb_url_token = finderMedia != null ? finderMedia.getThumb_url_token() : null;
        String strConcat2 = thumbUrl.concat(thumb_url_token != null ? thumb_url_token : "");
        if (x8.K0(strConcat)) {
            strConcat = strConcat2;
        }
        ImageView imageView = viewHolder.f236045e;
        imageView.setImageBitmap(null);
        p1 p1Var = p1.f319052a;
        d dVarE = p1Var.e();
        ((f5) n0.c(f5.class)).getClass();
        c cVarA = dVarE.a(new z3(strConcat, f40.f119621e));
        cVarA.f247286e = new g(null, null, 3, null);
        cVarA.h(p1Var.h(o1.f319025d));
        cVarA.c(imageView);
        viewHolder.f236051n.setVisibility(0);
    }
}
