package dj2;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import d05.z;
import kotlin.jvm.internal.o;
import oh5.f0;
import wi2.r;

/* loaded from: classes2.dex */
public final class d implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f211915a;

    public d(f fVar) {
        this.f211915a = fVar;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void b(String mediaId, m task) {
        o.g(mediaId, "mediaId");
        o.g(task, "task");
    }

    @Override // wi2.r
    public void c(String mediaId, m task, int i16, int i17) {
        o.g(mediaId, "mediaId");
        o.g(task, "task");
        f.a(this.f211915a, i16, i17);
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, m task, int i16, int i17) {
        o.g(mediaId, "mediaId");
        o.g(msg, "msg");
        o.g(task, "task");
        f.a(this.f211915a, i16, i17);
    }

    @Override // wi2.r
    public void e(String mediaId, m task, int i16, int i17) {
        o.g(mediaId, "mediaId");
        o.g(task, "task");
        f fVar = this.f211915a;
        if (fVar.f211921e) {
            return;
        }
        Context context = fVar.f211917a;
        f0 f0Var = null;
        VASActivity vASActivity = context instanceof VASActivity ? (VASActivity) context : null;
        if (vASActivity != null) {
            m2.j("Finder.GridFeedPreloadCore", "onPreloadStart loading:" + i16 + " waiting:" + i17, null);
            Activity parentActivity = vASActivity.getParentActivity();
            AppCompatActivity appCompatActivity = parentActivity instanceof AppCompatActivity ? (AppCompatActivity) parentActivity : null;
            if (appCompatActivity != null) {
                if (appCompatActivity instanceof FinderHomeUI) {
                    z zVar = z.f207384a;
                    FinderHomeTabFragment fragment = ((FinderHomeUIC) zVar.a(appCompatActivity).a(FinderHomeUIC.class)).getActiveFragment();
                    o.g(fragment, "fragment");
                    c1 c1VarA = zVar.b(fragment).a(h.class);
                    o.f(c1VarA, "get(...)");
                    ((h) c1VarA).F3();
                } else {
                    c1 c1VarA2 = z.f207384a.a(appCompatActivity).a(h.class);
                    o.f(c1VarA2, "get(...)");
                    ((h) c1VarA2).F3();
                }
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                c1 c1VarA3 = z.f207384a.a(vASActivity).a(h.class);
                o.f(c1VarA3, "get(...)");
                ((h) c1VarA3).F3();
            }
            fVar.f211921e = true;
        }
    }

    @Override // wi2.r
    public void f(String mediaId, int i16, int i17, String fileFormat, String codingFormat, m task) {
        o.g(mediaId, "mediaId");
        o.g(fileFormat, "fileFormat");
        o.g(codingFormat, "codingFormat");
        o.g(task, "task");
    }

    @Override // wi2.r
    public void g(String mediaId, int i16, long j16) {
        o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void h(String mediaId, boolean z16, int i16, m task, long j16, int i17, int i18) {
        o.g(mediaId, "mediaId");
        o.g(task, "task");
        f.a(this.f211915a, i17, i18);
    }
}
