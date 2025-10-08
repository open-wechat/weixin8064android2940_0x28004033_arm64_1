package gk1;

import android.content.res.Resources;
import com.tencent.wechat.iam.biz.y;
import com.tencent.wechat.mm.biz.a3;
import com.tencent.wechat.mm.biz.y2;
import com.tencent.wechat.mm.biz.z2;
import cv.f0;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f247860d;

    public f(a3 a3Var) {
        this.f247860d = a3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        y yVar = h.f247862a;
        a3 a3Var = this.f247860d;
        h.f247863b = a3Var.f203031e;
        LinkedList scenes = a3Var.f203030d;
        kotlin.jvm.internal.o.f(scenes, "scenes");
        if (!scenes.isEmpty()) {
            LinkedList<z2> scenes2 = a3Var.f203030d;
            kotlin.jvm.internal.o.f(scenes2, "scenes");
            for (z2 z2Var : scenes2) {
                if (z2Var.f203677d == y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_TIMELINE) {
                    h.f247864c = z2Var != null ? z2Var.f203678e : 0;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        f0.f206210a.a();
    }
}
