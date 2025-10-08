package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import wq4.zk0;

/* loaded from: classes13.dex */
public class e2 extends BaseAdapter {

    /* renamed from: d */
    public List f146158d = new LinkedList();

    /* renamed from: e */
    public long f146159e = -1;

    /* renamed from: f */
    public oh3.b2 f146160f;

    /* renamed from: g */
    public final /* synthetic */ RecordMsgImageUI f146161g;

    public e2(RecordMsgImageUI recordMsgImageUI, u1 u1Var) {
        this.f146161g = recordMsgImageUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public com.tencent.mm.plugin.fav.ui.gallery.c getItem(int i16) {
        return (com.tencent.mm.plugin.fav.ui.gallery.c) this.f146158d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f146158d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (i16 > this.f146158d.size()) {
            return 2;
        }
        return ((com.tencent.mm.plugin.fav.ui.gallery.c) this.f146158d.get(i16)).k();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MultiTouchImageView multiTouchImageView;
        boolean zF;
        View viewInflate = view;
        com.tencent.mm.plugin.fav.ui.gallery.c item = getItem(i16);
        Objects.toString(view);
        Objects.toString(viewGroup);
        item.k();
        int iK = item.k();
        boolean z16 = iK == 15 || iK == 4;
        RecordMsgImageUI recordMsgImageUI = this.f146161g;
        if (z16) {
            if (viewInflate == null) {
                viewInflate = new FavVideoView(recordMsgImageUI.getContext(), null);
                ((ArrayList) recordMsgImageUI.f146090f).add(viewInflate);
            }
            String strJ = item.j();
            List arrayList = (List) recordMsgImageUI.f146091g.get(strJ);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            FavVideoView favVideoView = (FavVideoView) viewInflate;
            arrayList.add(favVideoView);
            recordMsgImageUI.f146091g.put(strJ, arrayList);
            favVideoView.f95886i.setVisibility(8);
            favVideoView.setCallback(new d2(this));
            if (w6.k(strJ)) {
                favVideoView.setVideoData(strJ);
                favVideoView.setThumbView(item.w());
                m2.j("MicroMsg.ShowImageUI", "VideoPlay:  videoView.setVideoData(fullPath)", null);
            } else {
                m2.j("MicroMsg.ShowImageUI", "VideoPlay:  videoView.initThumbView thumbExist:%s", Boolean.valueOf(w6.k(item.w())));
                favVideoView.j(item.j(), true, item.i());
                favVideoView.setThumbView(item.w());
                oh3.b2 b2Var = this.f146160f;
                String strI = item.i();
                String str = recordMsgImageUI.f146097p;
                long j16 = this.f146159e;
                if (b2Var.f(strI, str, j16)) {
                    ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
                    if (hVar instanceof ol4.v) {
                        oh3.g2.O(((ol4.v) hVar).f(strI), str, j16, false);
                    }
                }
            }
            favVideoView.setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
            return viewInflate;
        }
        oh3.b2 b2Var2 = this.f146160f;
        zk0 zk0VarN = getItem(i16).n();
        String str2 = recordMsgImageUI.f146097p;
        long j17 = this.f146159e;
        Bitmap bitmapH = b2Var2.h(zk0VarN, str2, j17, false, false);
        if (bitmapH == null && (zF = b2Var2.f(zk0VarN.T, str2, j17))) {
            oh3.g2.O(zk0VarN, str2, j17, zF);
        }
        if (bitmapH == null) {
            m2.s("MicroMsg.ShowImageUI", "get image fail", null);
            if (viewInflate == null || (viewInflate instanceof MultiTouchImageView)) {
                viewInflate = View.inflate(viewGroup.getContext(), R.layout.eaf, null);
            }
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.crq);
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.download_image_icon);
            viewInflate.setLayoutParams(new Gallery.LayoutParams(-1, -1));
            return viewInflate;
        }
        Context context = viewGroup.getContext();
        if (viewInflate == null || !(viewInflate instanceof MultiTouchImageView)) {
            multiTouchImageView = new MultiTouchImageView(context, bitmapH.getWidth(), bitmapH.getHeight());
        } else {
            multiTouchImageView = (MultiTouchImageView) viewInflate;
            int width = bitmapH.getWidth();
            int height = bitmapH.getHeight();
            multiTouchImageView.f186055o = width;
            multiTouchImageView.f186056p = height;
        }
        multiTouchImageView.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        multiTouchImageView.setImageBitmap(bitmapH);
        multiTouchImageView.setMaxZoomDoubleTab(true);
        return multiTouchImageView;
    }
}
