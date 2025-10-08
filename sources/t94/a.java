package t94;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import h93.h;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import l44.a0;
import wq4.ja6;
import wq4.la6;
import wq4.ma6;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes14.dex */
public final class a extends h {

    /* renamed from: d */
    public final String f362755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f362755d = "MicroMsg.TopStory.TopStoryMultiTaskUIC";
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        String str = this.f362755d;
        o.g(info, "info");
        o.g(animateData, "animateData");
        byte[] bArr = info.field_data;
        la6 la6Var = new la6();
        try {
            la6Var.parseFrom(bArr);
        } catch (Exception e16) {
            m2.n(str, e16, "handleBallInfoClicked exception:%s", e16);
        }
        LinkedList linkedList = la6Var.f403921r;
        if (linkedList.size() <= 0) {
            m2.e(str, "handleBallInfoClicked, cache video list size == 0", null);
            return;
        }
        ja6 ja6Var = new ja6();
        ja6Var.f402224i = la6Var.f403919p;
        ja6Var.f402228p = la6Var.f403914h;
        ma6 ma6Var = (ma6) linkedList.get(0);
        ja6Var.f402227o = ma6Var;
        ja6Var.f402219d = ma6Var != null ? ma6Var.f404806h : null;
        ja6Var.f402221f = la6Var.f403912f;
        ja6Var.f402220e = la6Var.f403911e;
        ja6Var.f402222g = la6Var.f403913g;
        ja6Var.f402223h = la6Var.f403915i;
        String str2 = la6Var.f403916m;
        ja6Var.f402230r = str2;
        ja6Var.A = la6Var.f403918o;
        ja6Var.f402231s = la6Var.f403917n;
        ja6Var.f402226n = la6Var.f403920q;
        ja6Var.f402229q = la6Var.f403922s;
        Object[] objArr = new Object[2];
        objArr[0] = str2;
        objArr[1] = ma6Var != null ? ma6Var.f404806h : null;
        m2.j(str, "handleBallInfoClicked, contextId:%s videoId:%s", objArr);
        AppCompatActivity activity = getActivity();
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            ((a0) n0.c(a0.class)).b8(activity);
        } else {
            Intent intent = new Intent();
            try {
                intent.putExtra("key_context", ja6Var.toByteArray());
                r30 r30Var = new r30();
                r30Var.set(0, animateData);
                intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
            } catch (IOException unused) {
            }
            if (ja6Var.f402223h == 100203) {
                o1.h(activity, ".ui.video.fs.TopStoryMultiTaskFSVideoUI", intent);
            } else {
                o1.h(activity, ".ui.video.list.TopStoryMultiTaskListVideoUI", intent);
            }
        }
        getActivity().overridePendingTransition(0, 0);
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f362755d = "MicroMsg.TopStory.TopStoryMultiTaskUIC";
    }
}
