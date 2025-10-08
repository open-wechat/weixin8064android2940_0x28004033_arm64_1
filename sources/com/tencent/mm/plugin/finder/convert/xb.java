package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.ce2;

/* loaded from: classes2.dex */
public final class xb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ce2 f99235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f99236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f99237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f99238g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99239h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f99240i;

    public xb(ce2 ce2Var, FinderItem finderItem, od odVar, String str, c75.s0 s0Var, View view) {
        this.f99235d = ce2Var;
        this.f99236e = finderItem;
        this.f99237f = odVar;
        this.f99238g = str;
        this.f99239h = s0Var;
        this.f99240i = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        long j16;
        FinderObject feedObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNewsLayout$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ce2 ce2Var = this.f99235d;
        int integer = ce2Var.getInteger(3);
        od odVar = this.f99237f;
        FinderItem finderItem = this.f99236e;
        c75.s0 s0Var = this.f99239h;
        if (integer > 0) {
            Intent intent = new Intent();
            intent.putExtra("key_topic_type", ce2Var.getInteger(2));
            intent.putExtra("key_topic_title", ce2Var.getString(1));
            intent.putExtra("KEY_TOPIC_ID", ce2Var.getLong(0));
            com.tencent.mm.protobuf.g byteString = ce2Var.getByteString(4);
            if (byteString != null) {
                intent.putExtra("KEY_HOT_TOPIC_BUFFER", byteString.f181696a);
            }
            intent.putExtra("key_hot_topic_type", ce2Var.getInteger(2));
            intent.putExtra("KEY_CLICK_FEED_ID", finderItem != null ? Long.valueOf(finderItem.getId()) : null);
            intent.putExtra("key_ref_object_id", finderItem != null ? Long.valueOf(finderItem.getId()) : null);
            intent.putExtra("KEY_TAB_TYPE", odVar.f98486h);
            String str = this.f99238g;
            if (str == null) {
                str = "";
            }
            intent.putExtra("key_from_user", str);
            fz fzVar = jz.f126821y1;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.kh(context2, intent);
            j16 = 1;
        } else {
            Object obj = s0Var.f20435i;
            kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
            boolean zE0 = odVar.e0((BaseFinderFeed) obj);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshNewsLayout] hot news not support jump! isShowRealNameRecommendLayout=" + zE0, null);
            if (zE0) {
                View view2 = this.f99240i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNewsLayout$2$3$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNewsLayout$2$3$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            j16 = 0;
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long id6 = (finderItem == null || (feedObject = finderItem.getFeedObject()) == null) ? 0L : feedObject.getId();
        long j17 = ce2Var.getLong(0);
        String string = ce2Var.getString(1);
        String str2 = string == null ? "" : string;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        f3Var.zf(id6, 2L, j17, str2, j16, jzVar != null ? jzVar.f126830m : 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNewsLayout$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
