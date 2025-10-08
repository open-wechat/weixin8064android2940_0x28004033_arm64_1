package it2;

import ah0.v;
import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import com.tencent.mm.sdk.platformtools.m2;
import e65.u;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class f extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ GalleryPickerFragment f272382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(GalleryPickerFragment galleryPickerFragment) {
        super(3);
        this.f272382d = galleryPickerFragment;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LinkedList data = (LinkedList) obj2;
        long jLongValue = ((Number) obj3).longValue();
        o.g(data, "data");
        if (zBooleanValue) {
            List listT0 = n0.T0(data);
            Pattern pattern = v.f3296a;
            v.S(u.d(), new e(jLongValue, listT0, this.f272382d));
        } else {
            m2.s("MicroMsg.GalleryPickerFragment", "[onActivityCreated] onLoad failure!", null);
        }
        return f0.f319900a;
    }
}
