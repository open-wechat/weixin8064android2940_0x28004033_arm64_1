package eb1;

import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f220062a;

    /* renamed from: b, reason: collision with root package name */
    public final List f220063b;

    public l(String dialogContent, List sceneInfo) {
        o.g(dialogContent, "dialogContent");
        o.g(sceneInfo, "sceneInfo");
        this.f220062a = dialogContent;
        this.f220063b = sceneInfo;
    }

    public final boolean a(String scene) {
        o.g(scene, "scene");
        for (m mVar : this.f220063b) {
            if (TextUtils.equals(mVar.f220065b, scene) && mVar.f220064a) {
                return true;
            }
        }
        return false;
    }
}
