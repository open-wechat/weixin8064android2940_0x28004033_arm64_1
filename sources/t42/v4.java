package t42;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bi4;
import wq4.jc2;
import wq4.ss0;
import wq4.tb2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class v4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f361312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f361313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361314f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361315g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f361316h;

    public v4(w4 w4Var, Context context, y42.l0 l0Var, View view, String str) {
        this.f361312d = w4Var;
        this.f361313e = context;
        this.f361314f = l0Var;
        this.f361315g = view;
        this.f361316h = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        int i16;
        String necessary_params;
        com.tencent.mm.protobuf.g byteString;
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        bi4 next_object_info;
        String necessary_params2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FeedJumperSubtitleBubbleObserver$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f361313e;
        kotlin.jvm.internal.o.f(context, "$context");
        w4 w4Var = this.f361312d;
        w4Var.getClass();
        y42.l0 l0Var = this.f361314f;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        byte[] bArr = null;
        bArr = null;
        Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
        str = "";
        FinderJumpInfo finderJumpInfo = l0Var.f429607a;
        if (numValueOf != null && numValueOf.intValue() == 55) {
            NativeInfo native_info2 = finderJumpInfo.getNative_info();
            if (native_info2 != null && (necessary_params2 = native_info2.getNecessary_params()) != null) {
                str = necessary_params2;
            }
            tb2 tb2Var = new tb2();
            tb2Var.fromJson(str);
            r7.l lVarA = r7.a.a(str);
            if (lVarA instanceof r7.i) {
                tb2Var.set(0, Long.valueOf(ah0.v.Y(((r7.i) lVarA).j(gl.d4.COL_ID).toString())));
            }
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i17 = jzVar != null ? jzVar.f126830m : 0;
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            long j16 = tb2Var.getLong(0);
            NativeInfo native_info3 = finderJumpInfo.getNative_info();
            long j17 = (native_info3 == null || (next_object_info = native_info3.getNext_object_info()) == null) ? 0L : next_object_info.getLong(0);
            int integer = tb2Var.getInteger(8);
            String string = tb2Var.getString(1);
            long j18 = w4Var.f12657f;
            i16 = 1;
            j0Var.Md(context, null, j16, j17, integer, string, null, j18, i17);
        } else {
            i16 = 1;
            ss0 ss0Var = new ss0();
            NativeInfo native_info4 = finderJumpInfo.getNative_info();
            if (native_info4 == null || (necessary_params = native_info4.getNecessary_params()) == null) {
                necessary_params = "";
            }
            ss0Var.fromJson(necessary_params);
            String string2 = ss0Var.getString(20);
            if ((string2 == null || string2.length() == 0) != false) {
                BaseFinderFeed baseFinderFeed = l0Var.f429616f;
                ss0Var = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (object_extend = feedObject2.getObject_extend()) == null) ? null : (ss0) object_extend.getCustom(0);
            }
            Intent intent = new Intent();
            intent.putExtra("key_topic_type", 16);
            String string3 = ss0Var.getString(1);
            str = string3 != null ? string3 : "";
            long jY = ah0.v.Y(ss0Var.getString(20));
            jc2 jc2Var = (jc2) ss0Var.getCustom(19);
            long jY2 = ah0.v.Y(jc2Var != null ? jc2Var.getString(2) : null);
            intent.putExtra("key_topic_title", str);
            intent.putExtra("KEY_TOPIC_ID", jY);
            intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
            intent.putExtra("key_ref_object_id", jY2);
            intent.putExtra("key_topic_type", ss0Var.getInteger(21));
            jc2 jc2Var2 = (jc2) ss0Var.getCustom(19);
            if (jc2Var2 != null && (byteString = jc2Var2.getByteString(1)) != null) {
                bArr = byteString.f181696a;
            }
            intent.putExtra("KEY_NEXT_OBJECT_BUFFER", bArr);
            fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(context, intent);
        }
        y42.n nVar = y42.n.f429654a;
        kotlin.jvm.internal.o.f(context, "$context");
        View view2 = this.f361315g;
        y42.l0 l0Var2 = this.f361314f;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_control_str", this.f361316h);
        jSONObject.put("phase", i16);
        y42.n.b(nVar, context, view2, l0Var2, 0, null, null, jSONObject, null, 184, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FeedJumperSubtitleBubbleObserver$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
