package uj3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.z;
import di5.p;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a extends g {

    /* renamed from: r, reason: collision with root package name */
    public final Set f373434r;

    /* renamed from: s, reason: collision with root package name */
    public p f373435s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ViewGroup parent, z status, int i16) {
        super(parent, status, i16);
        o.g(parent, "parent");
        o.g(status, "status");
        this.f373434r = ph5.z.y0(new Integer[]{12, 13});
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g
    public boolean d(int i16) {
        return this.f373434r.contains(Integer.valueOf(i16));
    }
}
