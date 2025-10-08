package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class r0 extends kotlin.jvm.internal.m implements di5.a {
    public r0(Object obj) {
        super(0, obj, b2.class, "refreshMusicPickerListUI", "refreshMusicPickerListUI()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = (b2) this.receiver;
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        List<? extends MJMusicInfo> list = (List) ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65683m.f322077c.getValue();
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        b2Var.b4().getClass();
        ks0.e eVar = (ks0.e) ((os0.f) b2Var.G.getValue());
        eVar.getClass();
        if (list.hashCode() != eVar.f293856h) {
            list.size();
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MJMusicInfo) it.next()).getSongName());
            }
            x8.c1(arrayList, ",");
            eVar.f293856h = list.hashCode();
            ((TemplateClipMusicPickerComponentLayout) eVar.f293858j.getValue()).setLocalMJMusicInfoList(list);
        }
        return oh5.f0.f319900a;
    }
}
