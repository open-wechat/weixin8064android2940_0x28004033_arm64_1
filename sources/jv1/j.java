package jv1;

import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import pj0.p;
import pj0.u;
import pu4.o;

/* loaded from: classes10.dex */
public final class j implements p {

    /* renamed from: a */
    public final /* synthetic */ StickerPreviewView f284343a;

    public j(StickerPreviewView stickerPreviewView) {
        this.f284343a = stickerPreviewView;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) throws JSONException {
        o task = (o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        String str = task.f330818f.f183210i;
        StickerPreviewView stickerPreviewView = this.f284343a;
        if (kotlin.jvm.internal.o.b(str, stickerPreviewView.f93249J)) {
            m2.j(stickerPreviewView.f93250v, "onLoaderFin: " + status, null);
            if (status != u.f327774f) {
                stickerPreviewView.A(null);
                return;
            }
            ou4.j jVar = new ou4.j();
            StringBuilder sb6 = new StringBuilder();
            String str2 = pu4.i.f330809d;
            sb6.append(str2);
            sb6.append("preview/");
            String string = sb6.toString();
            kotlin.jvm.internal.o.g(string, "<set-?>");
            jVar.f322570c = string;
            jVar.b(str2 + "preview/");
            stickerPreviewView.A(jVar);
        }
    }
}
