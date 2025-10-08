package a24;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import d80.l2;
import e80.d1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import wq4.te0;
import xh3.g;
import xh3.h;
import xh3.n;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f807a = new a();

    public final void a(String taskId) {
        o.g(taskId, "taskId");
        m2.j("MicroMsg.StoryMixManager", "run cleanNullData data", null);
        ((l2) ((d1) n0.c(d1.class))).getClass();
        n nVar = n.f423880a;
        h hVar = n.f423881b;
        hVar.getClass();
        String str = h.f423862f;
        hVar.f423863d.delete(str, "taskId=?", new String[]{taskId});
    }

    public final void b(String taskId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(taskId, "taskId");
        m2.j("MicroMsg.StoryMixManager", "run cleanUnAvailableData data", null);
        ((l2) ((d1) n0.c(d1.class))).getClass();
        g gVarX0 = n.f423881b.x0(taskId);
        te0 te0Var = new te0();
        byte[] bArr = gVarX0 != null ? gVarX0.field_baseItemData : null;
        if (bArr == null) {
            te0Var = null;
        } else {
            try {
                te0Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        boolean z16 = false;
        m2.o("MicroMsg.mix_background.VideoEditStorageUtil", "cleanUnAvailableData, videoPath " + te0Var + "?.videoPath", new Object[0]);
        if (te0Var != null && te0Var.f410716y) {
            z16 = true;
        }
        if (z16) {
            w6.h(te0Var.f410698d);
        }
        w6.h(te0Var != null ? te0Var.f410701g : null);
        w6.h(te0Var != null ? te0Var.f410704m : null);
        w6.h(te0Var != null ? te0Var.f410703i : null);
    }
}
