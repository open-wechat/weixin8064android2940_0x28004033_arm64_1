package a44;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: b */
    public static boolean f982b;

    /* renamed from: a */
    public static final d f981a = new d();

    /* renamed from: c */
    public static final List f983c = c0.i("scene_shaderf.glsl", "scene_shaderv.glsl", "frag_framebuffer_plane.glsl", "vertex_framebuffer_plane.glsl", "texture_vertex_shader.glsl", "texture_fragment_shader.glsl", "bg_gradient_vertex_shader.glsl", "bg_gradient_fragment_shader.glsl");

    public final void a(Context context) throws Throwable {
        o.g(context, "context");
        kp.h.f293372a = f.f988a;
        if (b(context)) {
            f982b = true;
            m2.j("MicroMsg.DynamicBackgroundManager", "all exist, return", null);
            return;
        }
        kp.e eVar = kp.e.f293371a;
        File file = new File(eVar.b(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        eVar.a(context, "scene_shaderf.glsl", eVar.b(context) + "scene_shaderf.glsl");
        eVar.a(context, "scene_shaderv.glsl", eVar.b(context) + "scene_shaderv.glsl");
        eVar.a(context, "frag_framebuffer_plane.glsl", eVar.b(context) + "frag_framebuffer_plane.glsl");
        eVar.a(context, "vertex_framebuffer_plane.glsl", eVar.b(context) + "vertex_framebuffer_plane.glsl");
        eVar.a(context, "texture_vertex_shader.glsl", eVar.b(context) + "texture_vertex_shader.glsl");
        eVar.a(context, "texture_fragment_shader.glsl", eVar.b(context) + "texture_fragment_shader.glsl");
        eVar.a(context, "bg_gradient_vertex_shader.glsl", eVar.b(context) + "bg_gradient_vertex_shader.glsl");
        eVar.a(context, "bg_gradient_fragment_shader.glsl", eVar.b(context) + "bg_gradient_fragment_shader.glsl");
        f982b = b(context);
        m2.j("MicroMsg.DynamicBackgroundManager", "init done, ready[" + f982b + ']', null);
    }

    public final boolean b(Context context) {
        String strConcat;
        o.g(context, "context");
        String parent = context.getFilesDir().getParent();
        if (parent == null || (strConcat = parent.concat("/")) == null) {
            strConcat = "";
        }
        String strConcat2 = strConcat.concat("appbrand/glsl/");
        z7 z7VarA = z7.a(strConcat2);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.j("MicroMsg.DynamicBackgroundManager", "dir not exist", null);
            return false;
        }
        for (String str2 : f983c) {
            z7 z7VarA2 = z7.a(strConcat2 + str2);
            String str3 = z7VarA2.f199965f;
            if (str3 != null) {
                String strK2 = e8.k(str3, false, false);
                if (!str3.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
            if (!(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b))) {
                m2.j("MicroMsg.DynamicBackgroundManager", str2 + " not exist", null);
                return false;
            }
        }
        return true;
    }
}
