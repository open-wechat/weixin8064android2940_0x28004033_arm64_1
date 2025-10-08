package it2;

import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import ph5.n0;

/* loaded from: classes6.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f272383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f272384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GalleryPickerFragment f272385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LinkedList linkedList, long j16, GalleryPickerFragment galleryPickerFragment) {
        super(1);
        this.f272383d = linkedList;
        this.f272384e = j16;
        this.f272385f = galleryPickerFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.GalleryPickerFragment", "load cost=" + this.f272384e + "ms size=" + ((ArrayList) n0.T0(this.f272383d)).size(), null);
        int i16 = GalleryPickerFragment.f130066h;
        this.f272385f.getClass();
        throw null;
    }
}
