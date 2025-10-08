package com.tencent.mm.plugin.vlog.ui.video;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import ci3.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.vfs.w6;
import fn0.b;
import gi3.e;
import hi3.p;
import java.util.ArrayList;
import java.util.List;
import jc4.f0;
import jc4.h0;
import jc4.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import l65.m;
import ph5.b0;
import yi3.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxUI;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class VideoCompositionRemuxUI extends MMBaseActivity {

    /* renamed from: g */
    public f0 f166045g;

    /* renamed from: i */
    public RecordConfigProvider f166047i;

    /* renamed from: m */
    public b f166048m;

    /* renamed from: n */
    public q2 f166049n;

    /* renamed from: f */
    public final String f166044f = "MicroMsg.VideoCompositionRemuxUI[" + hashCode() + ']';

    /* renamed from: h */
    public final x f166046h = new x();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        Bundle bundle2;
        super.onCreate(bundle);
        String str2 = this.f166044f;
        m2.j(str2, "onCreate", null);
        setContentView(R.layout.d39);
        m2.j(str2, "initData", null);
        this.f166045g = new f0(this, null);
        e eVar = e.f247261c;
        eVar.f247262a = new a();
        eVar.f247263b.clear();
        this.f166047i = (RecordConfigProvider) getIntent().getParcelableExtra("KEY_PARAMS_CONFIG");
        m2.j(str2, "initMediaInfoFromProvider", null);
        b bVar = new b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        RecordConfigProvider recordConfigProvider = this.f166047i;
        if (recordConfigProvider != null) {
            ArrayList arrayList = recordConfigProvider.H;
            if (arrayList != null) {
                bVar.f231934l = arrayList;
            }
            ArrayList arrayList2 = recordConfigProvider.G;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                if (!(arrayList == null || arrayList.isEmpty()) && arrayList.size() == 1) {
                    Object obj = arrayList.get(0);
                    o.f(obj, "get(...)");
                    String str3 = (String) obj;
                    bVar.f231923a = str3;
                    bVar.f231927e = com.tencent.mm.plugin.sight.base.e.c(str3, true).f152630a;
                    String thumbPath = recordConfigProvider.C;
                    o.f(thumbPath, "thumbPath");
                    bVar.f231924b = thumbPath;
                }
            }
            bVar.f231936n = recordConfigProvider.M;
            if (!TextUtils.isEmpty(recordConfigProvider.A) && w6.k(recordConfigProvider.A)) {
                String inputVideoPath = recordConfigProvider.A;
                o.f(inputVideoPath, "inputVideoPath");
                bVar.f231923a = inputVideoPath;
                bVar.f231927e = com.tencent.mm.plugin.sight.base.e.c(recordConfigProvider.A, true).f152630a;
                String thumbPath2 = recordConfigProvider.C;
                o.f(thumbPath2, "thumbPath");
                bVar.f231924b = thumbPath2;
            }
        }
        this.f166048m = bVar;
        j jVar = j.f437087a;
        jVar.l(SystemClock.elapsedRealtime());
        RecordConfigProvider recordConfigProvider2 = this.f166047i;
        jVar.i(recordConfigProvider2 != null ? recordConfigProvider2.F : 0);
        RecordConfigProvider recordConfigProvider3 = this.f166047i;
        jVar.v((recordConfigProvider3 == null || (bundle2 = recordConfigProvider3.M) == null) ? 0 : bundle2.getInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 0));
        jVar.g(this.f166047i);
        b bVar2 = this.f166048m;
        if (bVar2 == null || (str = bVar2.f231923a) == null) {
            str = "";
        }
        jVar.p(str);
        m2.j(str2, "init media model", null);
        this.f166046h.d(p.f261969a, p.f261970b);
        b bVar3 = this.f166048m;
        o.d(bVar3);
        List listC = b0.c(bVar3.d());
        List listC2 = b0.c(2);
        Integer[] numArr = new Integer[1];
        b bVar4 = this.f166048m;
        numArr[0] = Integer.valueOf((bVar4 == null || !bVar4.f231925c) ? 0 : 1);
        this.f166049n = l.d(y0.b(), p1.f293216c, null, new h0(this, listC, listC2, numArr, null), 2, null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j(this.f166044f, "onDestroy", null);
        q2 q2Var = this.f166049n;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        e.f247261c.f247262a = null;
        j.f437087a.a();
        m.f296207a.a();
    }
}
