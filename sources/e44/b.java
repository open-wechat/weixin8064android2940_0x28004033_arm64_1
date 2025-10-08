package e44;

import android.content.Context;
import android.view.View;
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
import dz0.p7;
import dz0.qa;
import dz0.w6;
import f12.a1;
import g44.f;
import g44.j;
import gj0.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kj0.g;
import kotlin.jvm.internal.o;
import lq1.v;
import n40.n;
import oe2.o1;
import oe2.p1;
import oh5.l;
import ph5.c1;
import pp2.f5;
import v52.d5;
import v52.p3;
import w90.e;
import wq4.jp1;
import wq4.qu1;
import x90.x;
import yc2.m1;

/* loaded from: classes9.dex */
public final class b extends j {

    /* renamed from: b */
    public final String f218502b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f callback) {
        super(callback);
        o.g(callback, "callback");
        this.f218502b = "TaskBarSectionOtherViewLiveHelper";
    }

    @Override // g44.j
    public int a(MultiTaskInfo data) {
        o.g(data, "data");
        return R.drawable.cfy;
    }

    @Override // g44.j
    public String b(MultiTaskInfo multiTaskInfo) {
        String strR = is4.a.r(a3.f181960a, R.string.ro);
        o.f(strR, "getString(...)");
        return strR;
    }

    @Override // g44.j
    public void d(int i16, g44.b viewHolder, k viewModel) {
        String username;
        LinkedList<FinderMedia> media;
        String str = this.f218502b;
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        super.d(i16, viewHolder, viewModel);
        qu1 qu1Var = new qu1();
        try {
            qu1Var.parseFrom(((MultiTaskInfo) ((ArrayList) viewModel.f19559d).get(i16)).field_data);
        } catch (Throwable th6) {
            m2.e(str, "FinderLiveMultiTaskData parse fail", th6);
        }
        if (((FinderObject) qu1Var.getCustom(7)) == null) {
            return;
        }
        Context context = viewHolder.itemView.getContext();
        FinderObject finderObject = (FinderObject) qu1Var.getCustom(7);
        o.d(finderObject);
        FinderContact contact = finderObject.getContact();
        CharSequence nickname = contact != null ? contact.getNickname() : null;
        if (nickname == null) {
            nickname = "";
        }
        if (nickname.length() > 0) {
            x xVar = (x) n0.c(x.class);
            String str2 = ((Object) nickname) + is4.a.r(context, R.string.rp);
            ((e) xVar).getClass();
            nickname = a0.i(context, str2);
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
        if (thumb_url_token == null) {
            thumb_url_token = "";
        }
        String strConcat2 = thumbUrl.concat(thumb_url_token);
        if (x8.K0(strConcat)) {
            strConcat = strConcat2;
        }
        ImageView imageView = viewHolder.f236045e;
        imageView.setImageBitmap(null);
        p1 p1Var = p1.f319052a;
        c cVarA = p1Var.e().a(((p7) ((d5) n0.c(d5.class))).aa(strConcat, f40.f119621e));
        cVarA.f247286e = new g(null, null, 3, null);
        cVarA.h(p1Var.h(o1.f319025d));
        o.f(imageView, "<get-image>(...)");
        cVarA.c(imageView);
        jp1 liveInfo = finderObject.getLiveInfo();
        int integer = liveInfo != null ? liveInfo.getInteger(2) : 2;
        m2.j(str, "onBind live " + integer + ' ' + ((Object) nickname), null);
        if (integer == 1) {
            View view = viewHolder.f236049i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = viewHolder.f236050m;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = viewHolder.f236049i;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = viewHolder.f236050m;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/taskbar/ui/section/live/TaskBarSectionOtherViewLiveHelper", "onBindViewHolder", "(ILcom/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherView$BaseViewHolder;Lcom/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((w6) ((f5) n0.c(f5.class))).getClass();
            p3 p3Var = p3.f378610a;
            if (imageView != null && strConcat != null) {
                ((a1) ((qa) n0.c(qa.class))).ob(imageView, strConcat, 25);
            }
        }
        v vVar = (v) n0.c(v.class);
        View view5 = viewHolder.itemView;
        l[] lVarArr = new l[5];
        lVarArr[0] = new l("feed_id", ah0.v.t(finderObject.getId()));
        lVarArr[1] = new l("live_id", ah0.v.t(qu1Var.getLong(1)));
        ((n) ((o40.j) n0.c(o40.j.class))).getClass();
        m1 m1Var = m1.f434097d;
        lVarArr[2] = new l("comment_scene", "temp_15");
        FinderObject finderObject2 = (FinderObject) qu1Var.getCustom(7);
        if (finderObject2 == null || (username = finderObject2.getUsername()) == null) {
            username = "";
        }
        lVarArr[3] = new l("finder_username", username);
        String string = qu1Var.getString(6);
        lVarArr[4] = new l("session_buffer", string != null ? string : "");
        ((kq1.a) vVar).Xd(view5, c1.j(lVarArr));
        ((kq1.a) ((v) n0.c(v.class))).da(viewHolder.itemView, new a(finderObject));
        ((kq1.a) ((v) n0.c(v.class))).pe(viewHolder.itemView, "live_room_card_wamain");
        ((kq1.a) ((v) n0.c(v.class))).ae(viewHolder.itemView, 40, 26236);
    }
}
