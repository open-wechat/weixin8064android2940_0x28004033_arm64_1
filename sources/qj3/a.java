package qj3;

import android.text.TextUtils;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.base.AbsMusicPickerAutoRegisterComponentLayout;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class a implements b {

    /* renamed from: d */
    public final c f337608d;

    /* renamed from: e */
    public final String f337609e;

    public a(c status, String str, int i16, i iVar) {
        str = (i16 & 2) != 0 ? null : str;
        o.g(status, "status");
        this.f337608d = status;
        this.f337609e = str;
        ((AbsMusicPickerAutoRegisterComponentLayout) status).pluginList.add(this);
    }

    @Override // qj3.b
    public String name() {
        String str = this.f337609e;
        return TextUtils.isEmpty(str) ? getClass().getName() : str;
    }
}
