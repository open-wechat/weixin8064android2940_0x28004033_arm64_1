package ex3;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.g1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes4.dex */
public class b implements g1 {

    /* renamed from: d */
    public final Context f224483d;

    /* renamed from: e */
    public final Animation f224484e;

    /* renamed from: f */
    public final Animation f224485f;

    /* renamed from: g */
    public final Map f224486g;

    /* renamed from: h */
    public final HashSet f224487h;

    /* renamed from: i */
    public final HashMap f224488i;

    public b(Context context, i iVar, FrameLayout frameLayout, View view) {
        new HashMap();
        this.f224486g = new HashMap();
        this.f224487h = new HashSet();
        this.f224488i = new HashMap();
        l4.vb().getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        l4.vb().getClass();
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        this.f224483d = context;
        this.f224484e = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 0.0f);
        this.f224484e = AnimationUtils.loadAnimation(context, R.anim.an);
        this.f224485f = new ScaleAnimation(1.0f, 1.0f, 1.0f, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f224485f = AnimationUtils.loadAnimation(context, R.anim.ao);
    }

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void a(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.newabtest.AdNotLikeAbTestHelper");
        if (z16) {
            HashSet hashSet = this.f224487h;
            boolean zContains = hashSet.contains(Long.valueOf(j16));
            Map map = this.f224486g;
            if (zContains) {
                HashMap map2 = this.f224488i;
                if (map2.containsKey(Long.valueOf(j16)) ? ((Boolean) map2.get(Long.valueOf(j16))).booleanValue() : false) {
                    a aVar = (a) ((HashMap) map).get(Long.valueOf(j16));
                    if (aVar != null) {
                        aVar.a();
                    }
                }
            }
            ((HashMap) map).remove(Long.valueOf(j16));
            hashSet.remove(Long.valueOf(j16));
        }
        SnsMethodCalculate.markEndTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.newabtest.AdNotLikeAbTestHelper");
    }

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void b(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.newabtest.AdNotLikeAbTestHelper");
        SnsMethodCalculate.markEndTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.newabtest.AdNotLikeAbTestHelper");
    }
}
